package com.absensi.app.ui.absensi

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.Location.distanceBetween
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.provider.MediaStore
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.lifecycleScope
import com.absensi.app.data.repository.AbsensiRepository
import com.absensi.app.databinding.ActivityAbsensiBinding
import com.absensi.app.service.LocationService
import com.absensi.app.ui.BaseActivity
import com.absensi.app.utils.SessionManager
import com.absensi.app.ui.profile.HomeLocationActivity
import com.absensi.app.utils.GPSHelper
import java.io.FileOutputStream
import java.io.File

class AbsensiActivity : BaseActivity<AbsensiViewModel>() {

    private lateinit var binding: ActivityAbsensiBinding
    private lateinit var gpsHelper: GPSHelper

    override fun createViewModel(repository: AbsensiRepository, sessionManager: SessionManager): AbsensiViewModel {
        return AbsensiViewModel(repository, sessionManager)
    }

    private var tempPhotoFile: File? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAbsensiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        gpsHelper = GPSHelper(this)

        binding.buttonAbsenMasuk.setOnClickListener {
            lifecycleScope.launchWhenStarted {
                val home = runCatching { repository.getHomeLocation() }.getOrNull()
                if (home == null || home.latitude == null || home.longitude == null) {
                    Toast.makeText(
                        this@AbsensiActivity,
                        "Lokasi rumah belum diset. Silakan set lokasi rumah terlebih dahulu.",
                        Toast.LENGTH_LONG
                    ).show()
                    startActivity(Intent(this@AbsensiActivity, HomeLocationActivity::class.java))
                } else {
                    requestPermissionsAndCapture()
                }
            }
        }

        binding.buttonAbsenPulang.setOnClickListener {
            requestPermissionsAndCapturePulang()
        }

        viewModel.loading.observe(this) { loading ->
            binding.progressBar.visibility = if (loading == true) android.view.View.VISIBLE else android.view.View.GONE
        }

        viewModel.error.observe(this) { msg ->
            if (!msg.isNullOrEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.successMessage.observe(this) { msg ->
            if (!msg.isNullOrEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.lastEventType.observe(this) { type ->
            when (type) {
                "masuk" -> {
                    startTrackingServiceIfPossible()
                }
                "pulang" -> {
                    stopService(Intent(this, LocationService::class.java))
                }
            }
        }
    }

    private fun requestPermissionsAndCapture() {
        val needed = mutableListOf<String>()
        if (!hasPermission(Manifest.permission.CAMERA)) {
            needed.add(Manifest.permission.CAMERA)
        }
        if (!hasPermission(Manifest.permission.ACCESS_FINE_LOCATION)) {
            needed.add(Manifest.permission.ACCESS_FINE_LOCATION)
        }

        if (needed.isNotEmpty()) {
            ActivityCompat.requestPermissions(this, needed.toTypedArray(), REQ_PERMISSIONS_MASUK)
        } else {
            openCamera()
        }
    }

    private fun requestPermissionsAndCapturePulang() {
        val needed = mutableListOf<String>()
        if (!hasPermission(Manifest.permission.CAMERA)) {
            needed.add(Manifest.permission.CAMERA)
        }
        if (!hasPermission(Manifest.permission.ACCESS_FINE_LOCATION)) {
            needed.add(Manifest.permission.ACCESS_FINE_LOCATION)
        }

        if (needed.isNotEmpty()) {
            ActivityCompat.requestPermissions(this, needed.toTypedArray(), REQ_PERMISSIONS_PULANG)
        } else {
            openCameraPulang()
        }
    }

    private fun openCameraPulang() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (intent.resolveActivity(packageManager) == null) {
            Toast.makeText(this, "Kamera tidak tersedia", Toast.LENGTH_SHORT).show()
            return
        }

        val photoFile = File.createTempFile("absen_pulang_", ".jpg", cacheDir)
        tempPhotoFile = photoFile

        val uri: Uri = FileProvider.getUriForFile(
            this,
            "${packageName}.fileprovider",
            photoFile
        )
        intent.putExtra(MediaStore.EXTRA_OUTPUT, uri)
        startActivityForResult(intent, REQ_CAMERA_PULANG)
    }

    private fun hasPermission(permission: String): Boolean {
        return ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED
    }

    private fun openCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        if (intent.resolveActivity(packageManager) == null) {
            Toast.makeText(this, "Kamera tidak tersedia", Toast.LENGTH_SHORT).show()
            return
        }

        val photoFile = File.createTempFile("absen_masuk_", ".jpg", cacheDir)
        tempPhotoFile = photoFile

        val uri: Uri = FileProvider.getUriForFile(
            this,
            "${packageName}.fileprovider",
            photoFile
        )
        intent.putExtra(MediaStore.EXTRA_OUTPUT, uri)
        startActivityForResult(intent, REQ_CAMERA_MASUK)
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQ_PERMISSIONS_MASUK) {
            if (grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
                openCamera()
            } else {
                Toast.makeText(this, "Izin kamera dan lokasi diperlukan", Toast.LENGTH_SHORT).show()
            }
        } else if (requestCode == REQ_PERMISSIONS_PULANG) {
            if (grantResults.all { it == PackageManager.PERMISSION_GRANTED }) {
                openCameraPulang()
            } else {
                Toast.makeText(this, "Izin kamera dan lokasi diperlukan", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQ_CAMERA_MASUK && resultCode == Activity.RESULT_OK) {
            val file = tempPhotoFile
            if (file == null || !file.exists()) {
                Toast.makeText(this, "Foto tidak tersedia", Toast.LENGTH_SHORT).show()
                return
            }
            captureLocationAndAbsenMasuk(file)
        } else if (requestCode == REQ_CAMERA_PULANG && resultCode == Activity.RESULT_OK) {
            val file = tempPhotoFile
            if (file == null || !file.exists()) {
                Toast.makeText(this, "Foto tidak tersedia", Toast.LENGTH_SHORT).show()
                return
            }
            captureLocationAndAbsenPulang(file)
        }
    }

    private fun captureLocationAndAbsenMasuk(photoFile: File) {
        launchLocation { location ->
            val compressed = compressPhoto(photoFile)
            viewModel.absenMasuk(compressed, location)
        }
    }

    private fun captureLocationAndAbsenPulang(photoFile: File) {
        launchLocation { location ->
            val compressed = compressPhoto(photoFile)
            viewModel.absenPulang(compressed, location)
        }
    }

    private fun absenPulangWithLocation() {
        // No longer used directly, replaced by captureLocationAndAbsenPulang
    }

    private fun launchLocation(onLocation: (Location) -> Unit) {
        lifecycleScope.launchWhenStarted {
            val loc = runCatching { gpsHelper.getLastKnownLocation() }.getOrNull()
            if (loc == null) {
                Toast.makeText(this@AbsensiActivity, "Tidak bisa mendapatkan lokasi. Aktifkan GPS.", Toast.LENGTH_SHORT).show()
                return@launchWhenStarted
            }
            if (gpsHelper.isMock(loc)) {
                Toast.makeText(this@AbsensiActivity, "GPS palsu terdeteksi. Matikan aplikasi fake GPS terlebih dahulu.", Toast.LENGTH_LONG).show()
                return@launchWhenStarted
            }
            runCatching { repository.refreshWhitelistFromServer() }
            val whitelist = repository.isWfhWhitelist()
            if (!whitelist) {
                val home = runCatching { repository.getHomeLocation() }.getOrNull()
                if (home == null || home.latitude == null || home.longitude == null) {
                    Toast.makeText(
                        this@AbsensiActivity,
                        "Lokasi rumah belum diset. Silakan set lokasi rumah terlebih dahulu.",
                        Toast.LENGTH_LONG
                    ).show()
                    startActivity(Intent(this@AbsensiActivity, HomeLocationActivity::class.java))
                    return@launchWhenStarted
                }
                val result = FloatArray(1)
                distanceBetween(
                    home.latitude,
                    home.longitude,
                    loc.latitude,
                    loc.longitude,
                    result
                )
                val distanceMeters = result[0]
                if (distanceMeters > 50f) {
                    Toast.makeText(
                        this@AbsensiActivity,
                        "Anda berada di luar radius 50 meter dari lokasi rumah. Absen WFH tidak diizinkan.",
                        Toast.LENGTH_LONG
                    ).show()
                    return@launchWhenStarted
                }
            }
            onLocation(loc)
        }
    }

    private fun startTrackingServiceIfPossible() {
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            val intent = Intent(this, LocationService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                ContextCompat.startForegroundService(this, intent)
            } else {
                startService(intent)
            }
        } else {
            Toast.makeText(this, "Izin lokasi diperlukan untuk tracking WFH", Toast.LENGTH_SHORT).show()
        }
    }

    private fun compressPhoto(input: File): File {
        return try {
            if (input.length() <= 512 * 1024) {
                input
            } else {
                val original = BitmapFactory.decodeFile(input.absolutePath) ?: return input
                val maxDim = 1024
                val width = original.width
                val height = original.height
                val ratio = minOf(
                    maxDim.toFloat() / width.toFloat(),
                    maxDim.toFloat() / height.toFloat()
                )
                val scaled = if (ratio < 1f) {
                    Bitmap.createScaledBitmap(
                        original,
                        (width * ratio).toInt(),
                        (height * ratio).toInt(),
                        true
                    )
                } else {
                    original
                }
                val outFile = File.createTempFile("absen_masuk_compressed_", ".jpg", cacheDir)
                FileOutputStream(outFile).use { fos ->
                    scaled.compress(Bitmap.CompressFormat.JPEG, 80, fos)
                }
                if (scaled !== original) {
                    original.recycle()
                    scaled.recycle()
                } else {
                    original.recycle()
                }
                outFile
            }
        } catch (_: Exception) {
            input
        }
    }

    companion object {
        private const val REQ_PERMISSIONS_MASUK = 2001
        private const val REQ_PERMISSIONS_PULANG = 2002
        private const val REQ_CAMERA_MASUK = 3001
        private const val REQ_CAMERA_PULANG = 3002
    }
}
