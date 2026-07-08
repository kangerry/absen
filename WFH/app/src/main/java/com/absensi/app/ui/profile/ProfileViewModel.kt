package com.absensi.app.ui.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.absensi.app.data.repository.AbsensiRepository
import com.absensi.app.ui.BaseViewModel
import com.absensi.app.utils.SessionManager

data class ProfileUiState(
    val name: String = "",
    val nip: String = "",
    val nik: String = "",
    val employeeType: String = "",
    val position: String = "",
    val golongan: String = "",
    val workUnit: String = "",
    val status: String = "",
    val tipeAsn: String = "",
    val tmt: String = "",
    val kontrak: String = "",
    val ttl: String = "",
    val gender: String = "",
    val religion: String = "",
    val maritalStatus: String = "",
    val bloodType: String = "",
    val phone: String = "",
    val email: String = "",
    val lastEducation: String = "",
    val currentEducation: String = ""
)

class ProfileViewModel(
    private val repository: AbsensiRepository,
    private val sessionManager: SessionManager
) : BaseViewModel() {

    private val _profile = MutableLiveData(ProfileUiState())
    val profile: LiveData<ProfileUiState> = _profile

    private val _logoutSuccess = MutableLiveData<Boolean>()
    val logoutSuccess: LiveData<Boolean> = _logoutSuccess

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun loadProfile() {
        launchIO {
            try {
                val data = repository.getProfile()
                val tmt = data.joinDate.orEmpty()
                val kontrak = when {
                    !data.contractStartDate.isNullOrBlank() && !data.contractEndDate.isNullOrBlank() ->
                        data.contractStartDate + " s.d. " + data.contractEndDate
                    !data.contractStartDate.isNullOrBlank() -> data.contractStartDate
                    !data.contractEndDate.isNullOrBlank() -> data.contractEndDate
                    else -> ""
                }
                val ttl = when {
                    !data.placeOfBirth.isNullOrBlank() && !data.dateOfBirth.isNullOrBlank() ->
                        data.placeOfBirth + " , " + data.dateOfBirth
                    !data.placeOfBirth.isNullOrBlank() -> data.placeOfBirth
                    !data.dateOfBirth.isNullOrBlank() -> data.dateOfBirth
                    else -> ""
                }

                val state = ProfileUiState(
                    name = data.name.orEmpty(),
                    nip = data.nip.orEmpty(),
                    nik = data.nik.orEmpty(),
                    employeeType = data.employeeType.orEmpty(),
                    position = data.position.orEmpty(),
                    golongan = data.golongan.orEmpty(),
                    workUnit = data.workUnit.orEmpty(),
                    status = data.status.orEmpty(),
                    tipeAsn = data.tipeAsn.orEmpty(),
                    tmt = tmt,
                    kontrak = kontrak,
                    ttl = ttl,
                    gender = data.gender.orEmpty(),
                    religion = data.religion.orEmpty(),
                    maritalStatus = data.maritalStatus.orEmpty(),
                    bloodType = data.bloodType.orEmpty(),
                    phone = data.phone.orEmpty(),
                    email = data.email.orEmpty(),
                    lastEducation = data.lastEducation.orEmpty(),
                    currentEducation = data.currentEducation.orEmpty()
                )
                _profile.postValue(state)
            } catch (e: Exception) {
                _error.postValue(e.message ?: "Gagal memuat profil")
            }
        }
    }

    fun logout() {
        launchIO {
            try {
                sessionManager.setTrackingActive(false)
                repository.logout()
                _logoutSuccess.postValue(true)
            } catch (e: Exception) {
                _error.postValue(e.message ?: "Gagal logout")
            }
        }
    }
}
