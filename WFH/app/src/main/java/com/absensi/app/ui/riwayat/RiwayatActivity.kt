package com.absensi.app.ui.riwayat

import android.content.ActivityNotFoundException
import android.content.ContentValues
import android.content.Intent
import android.app.DatePickerDialog
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.absensi.app.data.repository.AbsensiRepository
import com.absensi.app.databinding.ActivityRiwayatBinding
import com.absensi.app.ui.BaseActivity
import com.absensi.app.utils.SessionManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.ResponseBody
import org.json.JSONObject
import retrofit2.HttpException
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class RiwayatActivity : BaseActivity<RiwayatViewModel>() {

    private lateinit var binding: ActivityRiwayatBinding
    private lateinit var adapter: RiwayatAdapter

    override fun createViewModel(repository: AbsensiRepository, sessionManager: SessionManager): RiwayatViewModel {
        return RiwayatViewModel(repository, sessionManager)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRiwayatBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = RiwayatAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        val today = Calendar.getInstance()
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val endDate = sdf.format(today.time)
        today.set(Calendar.DAY_OF_MONTH, 1)
        val startDate = sdf.format(today.time)

        binding.editStartDate.setText(startDate)
        binding.editEndDate.setText(endDate)

        val now = Calendar.getInstance()
        binding.editMonth.setText((now.get(Calendar.MONTH) + 1).toString())
        binding.editYear.setText(now.get(Calendar.YEAR).toString())

        binding.editStartDate.setOnClickListener {
            showDatePicker(binding.editStartDate.text.toString()) { selected ->
                binding.editStartDate.setText(selected)
            }
        }

        binding.editEndDate.setOnClickListener {
            showDatePicker(binding.editEndDate.text.toString()) { selected ->
                binding.editEndDate.setText(selected)
            }
        }

        binding.buttonFilter.setOnClickListener {
            loadHistory()
        }

        binding.buttonDownloadPdf.setOnClickListener {
            downloadMonthlyReport(isPdf = true)
        }

        binding.buttonDownloadExcel.setOnClickListener {
            downloadMonthlyReport(isPdf = false)
        }

        binding.swipeRefresh.setOnRefreshListener(SwipeRefreshLayout.OnRefreshListener {
            loadHistory()
        })

        viewModel.items.observe(this) { list ->
            adapter.submitList(list)
            binding.swipeRefresh.isRefreshing = false
        }

        viewModel.loading.observe(this) { loading ->
            binding.swipeRefresh.isRefreshing = loading == true
        }

        viewModel.error.observe(this) { msg ->
            if (!msg.isNullOrEmpty()) {
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
            }
        }

        loadHistory()
    }

    private fun loadHistory() {
        val start = binding.editStartDate.text.toString()
        val end = binding.editEndDate.text.toString()

        if (start.isEmpty() || end.isEmpty()) {
            Toast.makeText(this, "Isi rentang tanggal terlebih dahulu", Toast.LENGTH_SHORT).show()
            binding.swipeRefresh.isRefreshing = false
            return
        }

        viewModel.loadHistory(start, end)
    }

    private fun downloadMonthlyReport(isPdf: Boolean) {
        val month = binding.editMonth.text.toString().trim().toIntOrNull()
        val year = binding.editYear.text.toString().trim().toIntOrNull()

        if (month == null || year == null || month !in 1..12) {
            Toast.makeText(this, "Bulan/Tahun tidak valid", Toast.LENGTH_SHORT).show()
            return
        }

        val monthStr = String.format("%02d", month)
        val ext = if (isPdf) "pdf" else "xlsx"
        val mime = if (isPdf) {
            "application/pdf"
        } else {
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
        }

        val rawName = repository.getCachedUserName().trim()
        val safeName = rawName.replace(Regex("""[\\/:*?"<>|]"""), "_")
        val fileName = if (safeName.isNotEmpty()) {
            "daftar_hadir_${safeName}_${year}_${monthStr}.$ext"
        } else {
            "daftar_hadir_${year}_${monthStr}.$ext"
        }

        setDownloadEnabled(false)

        lifecycleScope.launchWhenStarted {
            try {
                val body = if (isPdf) {
                    repository.downloadAttendanceMonthlyPdf(year = year, month = month)
                } else {
                    repository.downloadAttendanceMonthlyExcel(year = year, month = month)
                }

                val uri = withContext(Dispatchers.IO) {
                    body.use { saveToDevice(fileName = fileName, mime = mime, body = it) }
                }

                if (uri != null) {
                    openDownloadedFile(uri, mime)
                    Toast.makeText(this@RiwayatActivity, "Berhasil diunduh: $fileName", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this@RiwayatActivity, "Gagal menyimpan file", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                val message = when (e) {
                    is HttpException -> {
                        val code = e.code()
                        val raw = runCatching { e.response()?.errorBody()?.string() }.getOrNull().orEmpty()
                        val serverMsg = runCatching { JSONObject(raw).optString("message") }.getOrNull().orEmpty()
                        when {
                            serverMsg.isNotBlank() -> serverMsg
                            code == 404 -> "Layanan unduhan tidak ditemukan (404). Pastikan aplikasi versi terbaru."
                            code == 401 -> "Sesi login habis. Silakan login ulang."
                            code == 403 -> "Tidak punya akses untuk mengunduh daftar hadir."
                            code == 422 -> "Bulan/Tahun tidak valid."
                            else -> "Gagal mengunduh file (HTTP $code)."
                        }
                    }
                    else -> e.message ?: "Gagal mengunduh file"
                }
                Toast.makeText(this@RiwayatActivity, message, Toast.LENGTH_SHORT).show()
            } finally {
                setDownloadEnabled(true)
            }
        }
    }

    private fun setDownloadEnabled(enabled: Boolean) {
        binding.buttonDownloadPdf.isEnabled = enabled
        binding.buttonDownloadExcel.isEnabled = enabled
        binding.editMonth.isEnabled = enabled
        binding.editYear.isEnabled = enabled
    }

    private fun saveToDevice(fileName: String, mime: String, body: ResponseBody): Uri? {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            val resolver = contentResolver
            val values = ContentValues().apply {
                put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                put(MediaStore.MediaColumns.MIME_TYPE, mime)
                put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
                put(MediaStore.MediaColumns.IS_PENDING, 1)
            }

            val uri = runCatching {
                resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
            }.getOrNull()

            if (uri != null) {
                val wrote = runCatching {
                    resolver.openOutputStream(uri, "w")?.use { output ->
                        body.byteStream().use { input ->
                            input.copyTo(output)
                        }
                    } ?: throw IllegalStateException("OutputStream null")
                }.isSuccess

                if (wrote) {
                    runCatching {
                        val pending = ContentValues().apply {
                            put(MediaStore.MediaColumns.IS_PENDING, 0)
                        }
                        resolver.update(uri, pending, null, null)
                    }
                    return uri
                } else {
                    runCatching { resolver.delete(uri, null, null) }
                }
            }
        }

        val file = File(cacheDir, fileName)
        runCatching { file.delete() }
        FileOutputStream(file).use { output ->
            body.byteStream().use { input ->
                input.copyTo(output)
            }
        }
        return FileProvider.getUriForFile(this, "${packageName}.fileprovider", file)
    }

    private fun openDownloadedFile(uri: Uri, mime: String) {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, mime)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        try {
            startActivity(Intent.createChooser(intent, "Buka file"))
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(this, "File tersimpan, tapi tidak ada aplikasi untuk membuka", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showDatePicker(initial: String, onSelected: (String) -> Unit) {
        val cal = Calendar.getInstance()
        if (initial.isNotEmpty()) {
            runCatching {
                val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                cal.time = sdf.parse(initial)!!
            }
        }

        val year = cal.get(Calendar.YEAR)
        val month = cal.get(Calendar.MONTH)
        val day = cal.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(this, { _, y, m, d ->
            val pickedCal = Calendar.getInstance()
            pickedCal.set(y, m, d)
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            onSelected(sdf.format(pickedCal.time))
        }, year, month, day).show()
    }
}
