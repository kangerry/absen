package com.absensi.app.data.model

import com.google.gson.annotations.SerializedName

data class AttendanceRequest(
    val latitude: Double,
    val longitude: Double,
    val method: String,
    val timestamp: String,
    val type: String
)

data class AttendanceResponse(
    val id: Long,
    val date: String,
    val checkIn: String?,
    val checkOut: String?,
    val status: String? = null
)

data class LocationLogRequest(
    val latitude: Double,
    val longitude: Double,
    val timestamp: String
)

data class SettingsResponse(
    val trackingIntervalMinutes: Int?,
    val officeLatitude: Double?,
    val officeLongitude: Double?,
    val radiusMeters: Double?
)

data class SimpleResponse(
    val success: Boolean,
    val message: String?
)

data class WfhTrackingResponse(
    @SerializedName("start_date")
    val startDate: String,
    @SerializedName("end_date")
    val endDate: String,
    val employee: WfhTrackingEmployee,
    val home: WfhTrackingHome,
    val summary: WfhTrackingSummary,
    val segments: List<WfhTrackingSegment>,
    val logs: List<WfhTrackingLog>
)

data class WfhTrackingEmployee(
    val id: Long,
    val name: String,
    val nip: String?,
    val nik: String?
)

data class WfhTrackingHome(
    val latitude: Double?,
    val longitude: Double?
)

data class WfhTrackingSummary(
    @SerializedName("total_logs")
    val totalLogs: Int,
    @SerializedName("outside_segments")
    val outsideSegments: Int,
    @SerializedName("total_outside_minutes")
    val totalOutsideMinutes: Double,
    @SerializedName("max_distance_label")
    val maxDistanceLabel: String,
    @SerializedName("warning_2km_count")
    val warning2kmCount: Int,
    @SerializedName("violation_5km_count")
    val violation5kmCount: Int,
    @SerializedName("radius_meters")
    val radiusMeters: Double,
    @SerializedName("home_stay_minutes")
    val homeStayMinutes: Double,
    @SerializedName("other_stay_minutes")
    val otherStayMinutes: Double,
    @SerializedName("travel_minutes")
    val travelMinutes: Double,
    @SerializedName("outside_total_minutes")
    val outsideTotalMinutes: Double,
    @SerializedName("outside_allowed_break_minutes")
    val outsideAllowedBreakMinutes: Double,
    @SerializedName("outside_violation_minutes")
    val outsideViolationMinutes: Double,
    @SerializedName("obedience_percent")
    val obediencePercent: Double
)

data class WfhTrackingSegment(
    @SerializedName("start_datetime")
    val startDatetime: String?,
    @SerializedName("end_datetime")
    val endDatetime: String?,
    @SerializedName("duration_label")
    val durationLabel: String?,
    @SerializedName("max_distance_label")
    val maxDistanceLabel: String?,
    @SerializedName("nearest_place")
    val nearestPlace: String?,
    val severity: String?,
    @SerializedName("max_latitude")
    val maxLatitude: Double?,
    @SerializedName("max_longitude")
    val maxLongitude: Double?
)

data class WfhTrackingLog(
    val latitude: Double,
    val longitude: Double,
    val datetime: String?,
    @SerializedName("distance_meters")
    val distanceMeters: Double?,
    @SerializedName("distance_label")
    val distanceLabel: String?,
    @SerializedName("outside_home_radius")
    val outsideHomeRadius: Boolean
)
