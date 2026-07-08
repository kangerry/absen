package com.absensi.app.ui.report

import android.app.DatePickerDialog
import android.os.Build
import android.os.Bundle
import android.provider.OpenableColumns
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import com.absensi.app.data.repository.AbsensiRepository
import com.absensi.app.databinding.ActivityUploadReportBinding
import com.absensi.app.ui.BaseActivity
import com.absensi.app.utils.SessionManager
import java.io.File
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Calendar

class UploadReportActivity : BaseActivity<UploadReportViewModel>() {

    private lateinit var binding: ActivityUploadReportBinding
    private var selectedDate: String? = null
    private var selectedFile: File? = null

    override fun createViewModel(repository: AbsensiRepository, sessionManager: SessionManager): UploadReportViewModel {
        return UploadReportViewModel(repository, sessionManager)
    }

    private val maxSizeBytes: Long = 5L * 1024L * 1024L

    private val pickFileLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            try {
                val input = contentResolver.openInputStream(uri)
                if (input != null) {
                    val tmpFile = File.createTempFile("wfh_report_", null, cacheDir)
                    tmpFile.outputStream().use { out ->
                        input.copyTo(out)
                    }

                    val size = tmpFile.length()
                    if (size > maxSizeBytes) {
                        tmpFile.delete()
                        selectedFile = null
                        binding.textSelectedFile.text = ""
                        Toast.makeText(
                            this,
                            "Dokumen terlalu besar (>${maxSizeBytes / (1024 * 1024)} MB). Mohon kecilkan ukuran file.",
                            Toast.LENGTH_LONG
                        ).show()
                        return@registerForActivityResult
                    }

                    selectedFile = tmpFile

                    var displayName: String? = null
                    contentResolver.query(uri, null, null, null, null)?.use { cursor ->
                        val nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                        if (nameIndex != -1 && cursor.moveToFirst()) {
                            displayName = cursor.getString(nameIndex)
                        }
                    }

                    val name = displayName ?: tmpFile.name
                    binding.textSelectedFile.text = name
                }
            } catch (_: Exception) {
                Toast.makeText(this, "Gagal membaca dokumen", Toast.LENGTH_SHORT).show()
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUploadReportBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonPickDate.setOnClickListener {
            showDatePicker()
        }

        binding.buttonPickFile.setOnClickListener {
            pickFileLauncher.launch("*/*")
        }

        binding.buttonUpload.setOnClickListener {
            val date = selectedDate
            val file = selectedFile
            if (date.isNullOrEmpty()) {
                Toast.makeText(this, "Silakan pilih tanggal WFH", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (file == null) {
                Toast.makeText(this, "Silakan pilih dokumen laporan", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            viewModel.upload(date, file)
        }

        viewModel.loading.observe(this) { loading ->
            binding.progressBar.visibility = if (loading == true) android.view.View.VISIBLE else android.view.View.GONE
        }

        viewModel.error.observe(this) { msg ->
            if (!msg.isNullOrEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.success.observe(this) { msg ->
            if (!msg.isNullOrEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val today = LocalDate.now()
            selectedDate = today.format(DateTimeFormatter.ISO_DATE)
            binding.textSelectedDate.text = selectedDate
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun showDatePicker() {
        val cal = Calendar.getInstance()
        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH)
        val day = cal.get(Calendar.DAY_OF_MONTH)

        val dlg = DatePickerDialog(this, { _, y, m, d ->
            val date = LocalDate.of(y, m + 1, d)
            selectedDate = date.format(DateTimeFormatter.ISO_DATE)
            binding.textSelectedDate.text = selectedDate
        }, year, month, day)

        dlg.show()
    }
}
