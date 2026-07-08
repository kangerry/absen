package com.absensi.app.ui.login

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.absensi.app.data.repository.AbsensiRepository
import com.absensi.app.ui.BaseViewModel
import com.absensi.app.utils.SessionManager
import org.json.JSONObject
import retrofit2.HttpException

class LoginViewModel(
    private val repository: AbsensiRepository,
    private val sessionManager: SessionManager
) : BaseViewModel() {

    private val _loading = MutableLiveData(false)
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _navigateToDashboard = MutableLiveData<Boolean>()
    val navigateToDashboard: LiveData<Boolean> = _navigateToDashboard

    private val _navigateToChangePassword = MutableLiveData<Boolean>()
    val navigateToChangePassword: LiveData<Boolean> = _navigateToChangePassword

    fun login(identity: String, password: String, deviceId: String?) {
        _loading.value = true
        _error.value = null

        launchIO {
            try {
                sessionManager.setTrackingActive(false) // Reset tracking status when logging in
                val result = repository.login(identity, password, deviceId)
                if (result.success) {
                    if (result.mustChangePassword) {
                        _navigateToChangePassword.postValue(true)
                    } else {
                        _navigateToDashboard.postValue(true)
                    }
                } else {
                    _error.postValue("Login gagal")
                }
            } catch (e: Exception) {
                val message = if (e is java.net.SocketTimeoutException) {
                    "Koneksi ke server timeout. Coba lagi."
                } else if (e is HttpException) {
                    val body = e.response()?.errorBody()?.string()
                    if (!body.isNullOrEmpty()) {
                        runCatching {
                            val json = JSONObject(body)
                            val errors = json.optJSONObject("errors")
                            val fromErrors = errors
                                ?.optJSONArray("identity")
                                ?.optString(0)
                                ?.takeUnless { it.isNullOrBlank() }
                            fromErrors
                                ?: json.optString("message").takeUnless { it.isNullOrBlank() }
                                ?: "Login gagal"
                        }.getOrDefault("Login gagal")
                    } else {
                        "Login gagal"
                    }
                } else {
                    e.message ?: "Login gagal"
                }
                _error.postValue(message)
            } finally {
                _loading.postValue(false)
            }
        }
    }
}
