package com.absensi.app.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.BatteryManager
import android.os.IBinder
import android.util.Log
import com.absensi.app.AbsensiApp
import androidx.core.app.NotificationCompat
import com.absensi.app.utils.DebugStore
import com.absensi.app.utils.GPSHelper
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class LocationService : Service() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var homeLatitude: Double? = null
    private var homeLongitude: Double? = null
    private var lastWarningLevel = 0

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        startForeground(1, createNotification())
        val app = applicationContext as AbsensiApp
        val sessionManager = app.sessionManager
        
        if (isPast2100()) {
            sessionManager.setTrackingActive(false)
            stopSelf()
            return
        }
        
        DebugStore.setTrackingActive(true)
        sessionManager.setTrackingActive(true)
        scope.launch { trackingLoop() }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // Memastikan service tetap berjalan meskipun aplikasi ditutup
        return START_STICKY
    }

    override fun onTaskRemoved(rootIntent: Intent?) {
        // Jika aplikasi di-swipe dari recent apps, kita coba restart service
        // agar tracking tetap berjalan, hanya jika masih aktif
        val app = applicationContext as AbsensiApp
        val sessionManager = app.sessionManager
        if (sessionManager.isTrackingActive()) {
            val restartServiceIntent = Intent(applicationContext, this.javaClass)
            restartServiceIntent.setPackage(packageName)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                startForegroundService(restartServiceIntent)
            } else {
                startService(restartServiceIntent)
            }
        }
        super.onTaskRemoved(rootIntent)
    }

    override fun onDestroy() {
        val app = applicationContext as AbsensiApp
        val sessionManager = app.sessionManager
        DebugStore.setTrackingActive(false)
        sessionManager.setTrackingActive(false)
        scope.cancel()
        super.onDestroy()
    }

    private fun createNotification(): Notification {
        val channelId = "location_channel"
        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Location Tracking",
                NotificationManager.IMPORTANCE_LOW
            )
            manager.createNotificationChannel(channel)
        }

        return NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_menu_mylocation)
            .setContentTitle("Absensi WFH")
            .setContentText("Pelacakan lokasi aktif")
            .setOngoing(true)
            .build()
    }

    private fun isPast2100(): Boolean {
        val cal = Calendar.getInstance()
        val hour = cal.get(Calendar.HOUR_OF_DAY)
        return hour >= 21
    }

    private suspend fun trackingLoop() {
        val app = applicationContext as AbsensiApp
        val repository = app.repository
        val sessionManager = app.sessionManager
        val gpsHelper = GPSHelper(this)
        var settings = repository.getTrackingSettings()

        runCatching {
            val home = repository.getHomeLocation()
            homeLatitude = home.latitude
            homeLongitude = home.longitude
        }

        while (sessionManager.isTrackingActive()) {
            if (isPast2100()) {
                sessionManager.setTrackingActive(false)
                break
            }
            
            val location = runCatching { gpsHelper.getLastKnownLocation() }.getOrNull()
            val now = System.currentTimeMillis()
            val ts = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date(now))

            if (location != null && !gpsHelper.isMock(location)) {
                val lat = location.latitude
                val lng = location.longitude
                try {
                    val sent = repository.sendLocationUpdate(lat, lng, ts)
                    if (!sent) {
                        repository.saveLocationOffline(lat, lng, ts)
                    }
                    Log.d("WFH-LocationService", "location sent lat=$lat lng=$lng ts=$ts")
                } catch (e: Exception) {
                    DebugStore.setError("LocationService", e.message)
                    repository.saveLocationOffline(lat, lng, ts)
                }
            } else {
                DebugStore.setError("LocationService", "Lokasi tidak tersedia atau GPS palsu terdeteksi. Matikan aplikasi fake GPS.")
                if (location != null && gpsHelper.isMock(location)) {
                    runCatching { scope.launch { repository.reportMockGps() } }
                }
            }

            val distanceFromHome = computeDistanceFromHome(location)
            handleDistanceWarnings(distanceFromHome)

            val delayMillis = computeNextIntervalMillis(settings, location)
            DebugStore.updateLocation(
                latitude = location?.latitude ?: 0.0,
                longitude = location?.longitude ?: 0.0,
                timestamp = ts,
                intervalMillis = delayMillis
            )

            delay(delayMillis)
            settings = repository.getTrackingSettings()
        }

        // Jika loop berhenti, hentikan service
        stopSelf()
    }

    private fun computeNextIntervalMillis(
        settings: com.absensi.app.data.repository.AbsensiRepository.TrackingSettings,
        location: android.location.Location?
    ): Long {
        val batteryManager = getSystemService(Context.BATTERY_SERVICE) as BatteryManager
        val level = batteryManager.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)
        val isBatteryLow = level in 0..15

        return if (isBatteryLow) 120_000L else 60_000L
    }

    private fun computeDistanceFromHome(location: android.location.Location?): Double? {
        val homeLat = homeLatitude
        val homeLng = homeLongitude
        if (location == null || homeLat == null || homeLng == null) return null

        val result = FloatArray(1)
        android.location.Location.distanceBetween(
            homeLat,
            homeLng,
            location.latitude,
            location.longitude,
            result
        )

        return result[0].toDouble()
    }

    private fun handleDistanceWarnings(distanceMeters: Double?) {
        if (distanceMeters == null) return

        when {
            distanceMeters > 5000 && lastWarningLevel < 2 -> {
                lastWarningLevel = 2
                playBeep()
                android.os.Handler(mainLooper).post {
                    android.widget.Toast.makeText(
                        this,
                        "Anda melakukan pelanggaran WFH (lebih dari 5 KM dari rumah).",
                        android.widget.Toast.LENGTH_LONG
                    ).show()
                }
            }
            distanceMeters > 2000 && lastWarningLevel < 1 -> {
                lastWarningLevel = 1
                playBeep()
                android.os.Handler(mainLooper).post {
                    android.widget.Toast.makeText(
                        this,
                        "Anda melakukan perjalanan lebih dari 2 KM dari rumah.",
                        android.widget.Toast.LENGTH_LONG
                    ).show()
                }
            }
            distanceMeters <= 2000 -> {
                lastWarningLevel = 0
            }
        }
    }

    private fun playBeep() {
        runCatching {
            val tone = android.media.ToneGenerator(android.media.AudioManager.STREAM_NOTIFICATION, 100)
            tone.startTone(android.media.ToneGenerator.TONE_PROP_BEEP, 1000)
        }
    }
}
