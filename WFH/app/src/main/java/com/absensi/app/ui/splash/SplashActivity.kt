package com.absensi.app.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.absensi.app.AbsensiApp
import com.absensi.app.ui.dashboard.DashboardActivity
import com.absensi.app.ui.login.LoginActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val repository = (application as AbsensiApp).repository
        
        lifecycleScope.launch {
            // Memberikan sedikit waktu delay untuk splash screen (opsional)
            delay(1000)
            
            val token = repository.getToken()
            if (!token.isNullOrEmpty()) {
                // Cek apakah token masih valid dengan mencoba fetch profile singkat
                val profile = runCatching { repository.getProfile() }.getOrNull()
                if (profile != null) {
                    startActivity(Intent(this@SplashActivity, DashboardActivity::class.java))
                } else {
                    // Token expired atau password berubah di server
                    repository.logout()
                    startActivity(Intent(this@SplashActivity, LoginActivity::class.java))
                }
            } else {
                startActivity(Intent(this@SplashActivity, LoginActivity::class.java))
            }
            finish()
        }
    }
}
