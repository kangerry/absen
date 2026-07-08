package com.absensi.app.data.model

data class AuthRequest(
    val identity: String,
    val password: String,
    val device_imei: String?
)

data class AuthResponse(
    val token: String,
    val user: UserDto
)

data class MeResponse(
    val user: UserDto
)

data class UserDto(
    val id: Long,
    val name: String,
    val email: String?,
    val nip: String?,
    val nik: String?,
    val position: String?,
    val workUnit: String?,
    val wfhWhitelist: Boolean?,
    val employeeType: String?,
    val golongan: String?,
    val status: String?,
    val tipeAsn: String?,
    val joinDate: String?,
    val contractStartDate: String?,
    val contractEndDate: String?,
    val placeOfBirth: String?,
    val dateOfBirth: String?,
    val gender: String?,
    val religion: String?,
    val maritalStatus: String?,
    val bloodType: String?,
    val phone: String?,
    val lastEducation: String?,
    val currentEducation: String?,
    val photoUrl: String?
)
