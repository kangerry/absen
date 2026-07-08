package com.absensi.app.ui.absensi

import android.location.Location
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.absensi.app.data.repository.AbsensiRepository
import com.absensi.app.ui.BaseViewModel
import com.absensi.app.utils.DebugStore
import com.absensi.app.utils.SessionManager
import android.util.Log
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AbsensiViewModel(
    private val repository: AbsensiRepository,
    private val sessionManager: SessionManager
) : BaseViewModel() {

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _successMessage = MutableLiveData<String?>()
    val successMessage: LiveData<String?> = _successMessage

    private val _lastEventType = MutableLiveData<String?>()
    val lastEventType: LiveData<String?> = _lastEventType

    private fun nowIso(): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
        return sdf.format(Date())
    }

    fun absenMasuk(photoFile: File, location: Location) {
        _loading.value = true
        _error.value = null

        val lat = location.latitude
        val lng = location.longitude
        val ts = nowIso()

        launchIO {
            try {
                repository.absenMasuk(photoFile, lat, lng, ts)
                sessionManager.setTrackingActive(true)
                DebugStore.setAttendanceEvent("Masuk lat=$lat lng=$lng ts=$ts")
                Log.d("WFH-Absensi", "Absen masuk lat=$lat lng=$lng ts=$ts")
                _successMessage.postValue("Absen masuk berhasil")
                _lastEventType.postValue("masuk")
            } catch (e: Exception) {
                DebugStore.setError("AbsenMasuk", e.message)
                _error.postValue(e.message ?: "Gagal absen masuk")
            } finally {
                _loading.postValue(false)
            }
        }
    }

    fun absenPulang(photoFile: File, location: Location) {
        _loading.value = true
        _error.value = null

        val lat = location.latitude
        val lng = location.longitude
        val ts = nowIso()

        launchIO {
            try {
                repository.absenPulang(photoFile, lat, lng, ts)
                sessionManager.setTrackingActive(false)
                DebugStore.setAttendanceEvent("Pulang lat=$lat lng=$lng ts=$ts")
                Log.d("WFH-Absensi", "Absen pulang lat=$lat lng=$lng ts=$ts")
                _successMessage.postValue("Absen pulang berhasil")
                _lastEventType.postValue("pulang")
            } catch (e: Exception) {
                DebugStore.setError("AbsenPulang", e.message)
                _error.postValue(e.message ?: "Gagal absen pulang")
            } finally {
                _loading.postValue(false)
            }
        }
    }
}
