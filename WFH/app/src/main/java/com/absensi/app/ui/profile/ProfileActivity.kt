package com.absensi.app.ui.profile

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import com.absensi.app.data.repository.AbsensiRepository
import com.absensi.app.databinding.ActivityProfileBinding
import com.absensi.app.ui.BaseActivity
import com.absensi.app.utils.SessionManager
import com.absensi.app.ui.login.LoginActivity
import com.absensi.app.ui.profile.HomeLocationActivity
import com.absensi.app.ui.profile.ChangePasswordActivity

class ProfileActivity : BaseActivity<ProfileViewModel>() {

    private lateinit var binding: ActivityProfileBinding

    override fun createViewModel(repository: AbsensiRepository, sessionManager: SessionManager): ProfileViewModel {
        return ProfileViewModel(repository, sessionManager)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.profile.observe(this) { state ->
            binding.textNameValue.text = state.name
            binding.textNipValue.text = state.nip
            binding.textNikValue.text = state.nik
            binding.textEmployeeTypeValue.text = state.employeeType
            binding.textPositionValue.text = state.position
            binding.textGolonganValue.text = state.golongan
            binding.textWorkUnitValue.text = state.workUnit
            binding.textStatusValue.text = state.status
            binding.textTipeAsnValue.text = state.tipeAsn
            binding.textTmtValue.text = state.tmt
            binding.textKontrakValue.text = state.kontrak
            binding.textTtlValue.text = state.ttl
            binding.textGenderValue.text = state.gender
            binding.textReligionValue.text = state.religion
            binding.textMaritalValue.text = state.maritalStatus
            binding.textBloodValue.text = state.bloodType
            binding.textPhoneValue.text = state.phone
            binding.textEmailValue.text = state.email
            binding.textLastEducationValue.text = state.lastEducation
            binding.textCurrentEducationValue.text = state.currentEducation
        }

        viewModel.logoutSuccess.observe(this) { ok ->
            if (ok == true) {
                // Hentikan service GPS saat logout
                stopService(Intent(this, com.absensi.app.service.LocationService::class.java))
                
                val intent = Intent(this, LoginActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                }
                startActivity(intent)
            }
        }

        viewModel.error.observe(this) { msg ->
            if (!msg.isNullOrEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
            }
        }

        binding.buttonHomeLocation.setOnClickListener {
            startActivity(Intent(this, HomeLocationActivity::class.java))
        }

        binding.buttonChangePassword.setOnClickListener {
            startActivity(Intent(this, ChangePasswordActivity::class.java))
        }

        binding.buttonLogout.setOnClickListener {
            viewModel.logout()
        }

        viewModel.loadProfile()
    }
}
