package com.absensi.app.data.api

import com.absensi.app.data.model.AttendanceRequest
import com.absensi.app.data.model.AttendanceResponse
import com.absensi.app.data.model.AuthRequest
import com.absensi.app.data.model.AuthResponse
import com.absensi.app.data.model.MeResponse
import com.absensi.app.data.model.ChangePasswordRequest
import com.absensi.app.data.model.LocationLogRequest
import com.absensi.app.data.model.SimpleResponse
import com.absensi.app.data.model.SettingsResponse
import com.absensi.app.data.model.HomeLocationRequest
import com.absensi.app.data.model.HomeLocationResponse
import com.absensi.app.data.model.WfhTrackingResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query
import retrofit2.http.Streaming
import retrofit2.http.Url

interface AbsensiApi {

    @POST("api/auth/login")
    suspend fun login(
        @Body body: AuthRequest
    ): AuthResponse

    @POST("api/absensi")
    suspend fun submitAttendance(
        @Body body: AttendanceRequest
    ): AttendanceResponse

    @Multipart
    @POST("api/absen/masuk")
    suspend fun absenMasuk(
        @Part photo: MultipartBody.Part,
        @Part("latitude") latitude: RequestBody,
        @Part("longitude") longitude: RequestBody,
        @Part("timestamp") timestamp: RequestBody
    ): AttendanceResponse

    @Multipart
    @POST("api/absen/pulang")
    suspend fun absenPulang(
        @Part photo: MultipartBody.Part,
        @Part("latitude") latitude: RequestBody,
        @Part("longitude") longitude: RequestBody,
        @Part("timestamp") timestamp: RequestBody
    ): AttendanceResponse

    @Multipart
    @POST("api/absen/wfh-report")
    suspend fun uploadWfhReport(
        @Part("date") date: RequestBody,
        @Part wfhReport: MultipartBody.Part
    ): SimpleResponse

    @POST("api/location-log")
    suspend fun sendLocationLog(
        @Body body: LocationLogRequest
    ): SimpleResponse

    @POST("api/location-log/mock-gps")
    suspend fun reportMockGps(): SimpleResponse

    @GET("api/settings")
    suspend fun getSettings(): SettingsResponse

    @GET("api/home-location")
    suspend fun getHomeLocation(): HomeLocationResponse

    @POST("api/home-location")
    suspend fun setHomeLocation(
        @Body body: HomeLocationRequest
    ): SimpleResponse

    @GET("api/absensi")
    suspend fun getAttendanceHistory(
        @Query("start_date") startDate: String,
        @Query("end_date") endDate: String
    ): List<AttendanceResponse>

    @POST("api/auth/logout")
    suspend fun logout(): SimpleResponse

    @POST("api/auth/change-password")
    suspend fun changePassword(
        @Body body: ChangePasswordRequest
    ): SimpleResponse

    @GET("api/auth/me")
    suspend fun me(): MeResponse

    @GET("api/wfh/tracking")
    suspend fun getWfhTracking(
        @Query("start_date") startDate: String,
        @Query("end_date") endDate: String
    ): WfhTrackingResponse

    @Multipart
    @POST("api/auth/photo")
    suspend fun uploadProfilePhoto(
        @Part photo: MultipartBody.Part
    ): SimpleResponse

    @Streaming
    @GET("api/reports/attendance/pdf")
    suspend fun downloadAttendanceMonthlyPdf(
        @Query("year") year: Int,
        @Query("month") month: Int,
        @Query("employee_id") employeeId: Int = 0,
        @Query("late_rule") lateRule: String = "new_0930"
    ): ResponseBody

    @Streaming
    @GET("api/reports/attendance/excel")
    suspend fun downloadAttendanceMonthlyExcel(
        @Query("year") year: Int,
        @Query("month") month: Int,
        @Query("employee_id") employeeId: Int = 0,
        @Query("late_rule") lateRule: String = "new_0930"
    ): ResponseBody

    @GET
    suspend fun downloadFile(
        @Url url: String
    ): ResponseBody
}
