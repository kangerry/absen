package com.absensi.app.ui.report

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.absensi.app.data.repository.AbsensiRepository
import com.absensi.app.ui.BaseViewModel
import com.absensi.app.utils.SessionManager
import java.io.File

class UploadReportViewModel(
    private val repository: AbsensiRepository,
    private val sessionManager: SessionManager
) : BaseViewModel() {

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _success = MutableLiveData<String?>()
    val success: LiveData<String?> = _success

    fun upload(date: String, file: File) {
        _loading.value = true
        _error.value = null

        launchIO {
            try {
                val ok = repository.uploadWfhReport(date, file)
                if (ok) {
                    _success.postValue("Upload laporan berhasil")
                } else {
                    _error.postValue("Upload laporan gagal")
                }
            } catch (e: Exception) {
                _error.postValue(e.message ?: "Upload laporan gagal")
            } finally {
                _loading.postValue(false)
            }
        }
    }
}
