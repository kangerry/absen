package com.absensi.app.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("session_prefs", Context.MODE_PRIVATE)

    fun saveToken(token: String) {
        prefs.edit().putString("token", token).apply()
    }

    fun getToken(): String? = prefs.getString("token", null)

    fun clear() {
        prefs.edit().clear().apply()
    }

    fun saveWfhWhitelist(value: Boolean) {
        prefs.edit().putBoolean("wfh_whitelist", value).apply()
    }

    fun isWfhWhitelist(): Boolean = prefs.getBoolean("wfh_whitelist", false)

    fun saveUserIdentity(
        name: String,
        nip: String?,
        nik: String?,
        position: String?,
        workUnit: String?
    ) {
        prefs.edit()
            .putString("user_name", name)
            .putString("user_nip", nip)
            .putString("user_nik", nik)
            .putString("user_position", position)
            .putString("user_work_unit", workUnit)
            .apply()
    }

    fun getUserName(): String? = prefs.getString("user_name", null)
    fun getUserNip(): String? = prefs.getString("user_nip", null)
    fun getUserNik(): String? = prefs.getString("user_nik", null)
    fun getUserPosition(): String? = prefs.getString("user_position", null)
    fun getUserWorkUnit(): String? = prefs.getString("user_work_unit", null)

    fun saveLastCheckIn(lat: Double, lng: Double, timestamp: String) {
        prefs.edit()
            .putString("last_check_in_lat", lat.toString())
            .putString("last_check_in_lng", lng.toString())
            .putString("last_check_in_ts", timestamp)
            .apply()
    }

    fun getLastCheckInLat(): Double? =
        prefs.getString("last_check_in_lat", null)?.toDoubleOrNull()

    fun getLastCheckInLng(): Double? =
        prefs.getString("last_check_in_lng", null)?.toDoubleOrNull()

    fun getLastCheckInTimestamp(): String? =
        prefs.getString("last_check_in_ts", null)

    fun setTrackingActive(active: Boolean) {
        prefs.edit().putBoolean("tracking_active", active).apply()
        DebugStore.setTrackingActive(active)
    }

    fun isTrackingActive(): Boolean {
        return prefs.getBoolean("tracking_active", false)
    }
}
