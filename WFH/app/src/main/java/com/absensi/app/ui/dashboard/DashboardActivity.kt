package com.absensi.app.ui.dashboard

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.graphics.BitmapFactory
import android.view.View
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.absensi.app.data.repository.AbsensiRepository
import com.absensi.app.databinding.ActivityDashboardBinding
import com.absensi.app.service.LocationService
import com.absensi.app.ui.BaseActivity
import com.absensi.app.utils.SessionManager
import com.absensi.app.ui.absensi.AbsensiActivity
import com.absensi.app.ui.profile.ProfileActivity
import com.absensi.app.ui.report.UploadReportActivity
import com.absensi.app.ui.riwayat.RiwayatActivity
import com.absensi.app.ui.tracking.TrackingActivity
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import android.location.Geocoder
import java.util.Locale
import com.absensi.app.utils.DebugState
import kotlinx.coroutines.Job
import java.util.Calendar

class DashboardActivity : BaseActivity<DashboardViewModel>() {

    private lateinit var binding: ActivityDashboardBinding
    private var refreshCheckInJob: Job? = null

    override fun createViewModel(repository: AbsensiRepository, sessionManager: SessionManager): DashboardViewModel {
        return DashboardViewModel(repository, sessionManager)
    }

    override fun onResume() {
        super.onResume()
        refreshLastCheckInInfo()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonAbsensi.setOnClickListener {
            startActivity(Intent(this, AbsensiActivity::class.java))
        }

        binding.buttonRiwayat.setOnClickListener {
            startActivity(Intent(this, RiwayatActivity::class.java))
        }

        binding.buttonProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        binding.buttonChangePhoto.setOnClickListener {
            if (!hasLocationPermission()) {
                // reuse permission pattern if needed; here no special permission required
            }
            val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
                type = "image/*"
            }
            startActivityForResult(Intent.createChooser(intent, "Pilih Foto Profil"), 1010)
        }

        binding.buttonUploadReport.setOnClickListener {
            startActivity(Intent(this, UploadReportActivity::class.java))
        }

        binding.buttonTracking.setOnClickListener {
            startActivity(Intent(this, TrackingActivity::class.java))
        }

        binding.buttonTracking.setOnLongClickListener {
            val visible = binding.cardDebug.visibility == View.VISIBLE
            if (visible) {
                binding.cardDebug.visibility = View.GONE
            } else {
                binding.cardDebug.visibility = View.VISIBLE
                viewModel.refreshDebug()
            }
            true
        }

        binding.buttonRefreshDebug.setOnClickListener {
            viewModel.refreshDebug()
            Toast.makeText(this, "Debug di-refresh", Toast.LENGTH_SHORT).show()
        }

        viewModel.debugState.observe(this) { state ->
            if (state == null) return@observe

            binding.textTrackingStatus.text =
                "Status tracking: " + if (state.trackingActive) "Aktif" else "Tidak aktif"

            val gpsText = if (state.lastLatitude != null && state.lastLongitude != null && state.lastTimestamp != null) {
                "Last GPS: ${state.lastLatitude}, ${state.lastLongitude} @ ${state.lastTimestamp}"
            } else {
                "Last GPS: -"
            }
            binding.textLastGps.text = gpsText

            val intervalText = if (state.lastIntervalMillis != null && state.lastIntervalMillis > 0) {
                val minutes = state.lastIntervalMillis / 60000
                "Interval: ${minutes} menit"
            } else {
                "Interval: -"
            }
            binding.textInterval.text = intervalText

            val attendanceText = state.lastAttendanceEvent ?: "-"
            binding.textLastAttendance.text = "Last Absen: $attendanceText"

            val errorText = state.lastError ?: "-"
            binding.textLastError.text = "Last Error: $errorText"
        }

        viewModel.refreshDebug()

        lifecycleScope.launch {
            val profile = runCatching { repository.getProfile() }.getOrNull()
            val name = profile?.name.orEmpty()
            binding.textWelcomeTitle.text = "Selamat Datang Di Monitoring WFH"
            binding.textWelcomeSubtitle.text = "Sdr(i) $name"


            val photoUrl = profile?.photoUrl
            if (!photoUrl.isNullOrBlank()) {
                val bytes = runCatching { repository.downloadFile(photoUrl) }.getOrNull()
                if (bytes != null && bytes.isNotEmpty()) {
                    val bitmap = withContext(Dispatchers.Default) {
                        BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
                    }
                    if (bitmap != null) {
                        binding.imageProfile.setImageBitmap(bitmap)
                    }
                }
            }
        }

        refreshLastCheckInInfo()
        maybeResumeTracking()
    }

    private fun refreshLastCheckInInfo() {
        refreshCheckInJob?.cancel()
        refreshCheckInJob = lifecycleScope.launch {
            val isWhitelist = repository.isWfhWhitelist()

            var coordLat: Double? = null
            var coordLng: Double? = null
            var label: String = "Koordinat Absen Masuk"

            if (isWhitelist) {
                val home = runCatching { repository.getHomeLocation() }.getOrNull()
                if (home != null && home.latitude != null && home.longitude != null) {
                    coordLat = home.latitude
                    coordLng = home.longitude
                    label = "Koordinat WFH (Rumah)"
                }
            } else {
                val last = repository.getLastCheckIn()
                if (last != null) {
                    coordLat = last.first
                    coordLng = last.second
                }
            }

            if (coordLat == null || coordLng == null) {
                binding.textLastCheckIn.visibility = View.GONE
                return@launch
            }

            val lat = coordLat!!
            val lng = coordLng!!

            val area = withContext(Dispatchers.IO) {
                try {
                    val geocoder = Geocoder(this@DashboardActivity, Locale.getDefault())
                    val list = geocoder.getFromLocation(lat, lng, 1)
                    val addr = list?.firstOrNull()
                    if (addr != null) {
                        listOfNotNull(
                            addr.subLocality,
                            addr.locality,
                            addr.subAdminArea,
                            addr.adminArea
                        ).distinct().joinToString(", ")
                    } else {
                        null
                    }
                } catch (_: Exception) {
                    null
                }
            }

            val sb = StringBuilder()
            sb.append("$label: $lat, $lng")
            if (!area.isNullOrBlank()) {
                sb.append("\nWilayah: $area")
            }

            binding.textLastCheckIn.visibility = View.VISIBLE
            binding.textLastCheckIn.text = sb.toString()
        }
    }

    override fun onBackPressed() {
        // Alih-alih menutup aplikasi, kita sembunyikan ke background
        // agar service tracking tetap berjalan stabil
        moveTaskToBack(true)
    }

    private fun isPast2100(): Boolean {
        val cal = Calendar.getInstance()
        val hour = cal.get(Calendar.HOUR_OF_DAY)
        return hour >= 21
    }

    private fun maybeResumeTracking() {
        lifecycleScope.launch {
            if (isPast2100()) {
                sessionManager.setTrackingActive(false)
                return@launch
            }

            val hasOpen = runCatching { repository.hasOpenAttendanceToday() }.getOrDefault(false)
            if (hasOpen) {
                sessionManager.setTrackingActive(true)
            }

            if (sessionManager.isTrackingActive() && hasLocationPermission()) {
                val intent = Intent(this@DashboardActivity, LocationService::class.java)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    ContextCompat.startForegroundService(this@DashboardActivity, intent)
                } else {
                    startService(intent)
                }
                viewModel.refreshDebug()
            }
        }
    }

    private fun hasLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1010 && resultCode == RESULT_OK && data?.data != null) {
            val uri = data.data ?: return
            lifecycleScope.launch {
                try {
                    val input = contentResolver.openInputStream(uri)
                    if (input != null) {
                        val tmpFile = java.io.File.createTempFile("profile_", ".jpg", cacheDir)
                        tmpFile.outputStream().use { out ->
                            input.copyTo(out)
                        }
                        val ok = runCatching { repository.uploadProfilePhoto(tmpFile) }.getOrDefault(false)
                        if (ok) {
                            val bytes = withContext(Dispatchers.IO) {
                                tmpFile.readBytes()
                            }
                            val bitmap = withContext(Dispatchers.Default) {
                                BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
                            }
                            if (bitmap != null) {
                                binding.imageProfile.setImageBitmap(bitmap)
                            }
                            Toast.makeText(this@DashboardActivity, "Foto profil berhasil diperbarui", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(this@DashboardActivity, "Gagal mengupload foto profil", Toast.LENGTH_SHORT).show()
                        }
                    }
                } catch (_: Exception) {
                    Toast.makeText(this@DashboardActivity, "Terjadi kesalahan saat memproses foto", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
