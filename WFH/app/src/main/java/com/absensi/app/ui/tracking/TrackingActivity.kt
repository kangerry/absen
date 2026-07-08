package com.absensi.app.ui.tracking

import android.app.DatePickerDialog
import android.content.Context.MODE_PRIVATE
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.RecyclerView
import com.absensi.app.BuildConfig
import com.absensi.app.data.model.WfhTrackingResponse
import com.absensi.app.data.model.WfhTrackingSegment
import com.absensi.app.data.repository.AbsensiRepository
import com.absensi.app.databinding.ActivityTrackingBinding
import com.absensi.app.ui.BaseActivity
import com.absensi.app.utils.DebugState
import com.absensi.app.utils.GPSHelper
import com.absensi.app.utils.SessionManager
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.tileprovider.tilesource.XYTileSource
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.CustomZoomButtonsController
import org.osmdroid.views.overlay.Marker
import org.osmdroid.views.overlay.Polygon
import org.osmdroid.views.overlay.Polyline
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlin.math.cos
import kotlin.math.sin

class TrackingActivity : BaseActivity<TrackingViewModel>() {

    private lateinit var binding: ActivityTrackingBinding
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    private var startDate: String = dateFormat.format(Calendar.getInstance().time)
    private var endDate: String = startDate
    private var refreshTrackingStatusJob: kotlinx.coroutines.Job? = null

    private var pathLayer: Polyline? = null
    private var markerHome: Marker? = null
    private var markerStart: Marker? = null
    private var markerEnd: Marker? = null
    private var markerMyLocation: Marker? = null
    private var homeCircle: Polygon? = null

    override fun createViewModel(repository: AbsensiRepository, sessionManager: SessionManager): TrackingViewModel {
        return TrackingViewModel(repository, sessionManager)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTrackingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Configuration.getInstance().load(this, getSharedPreferences("osmdroid", MODE_PRIVATE))
        Configuration.getInstance().userAgentValue = packageName

        setupMap()
        setupList()

        binding.buttonBack.setOnClickListener { finish() }
        binding.buttonPickDate.setOnClickListener { showDateRangePicker() }
        binding.buttonRefresh.setOnClickListener { load() }
        binding.buttonMyLocation.setOnClickListener { showMyLocation() }

        viewModel.state.observe(this) { state ->
            binding.progressBar.visibility = if (state.loading) View.VISIBLE else View.GONE
            if (!state.errorMessage.isNullOrBlank()) {
                Toast.makeText(this, state.errorMessage, Toast.LENGTH_SHORT).show()
            }
            state.payload?.let { render(it) }
        }

        viewModel.debugState.observe(this) { debugState ->
            updateTrackingStatus(debugState)
        }

        viewModel.refreshDebug()
        updateDateLabel()
        load()
    }

    private fun updateTrackingStatus(debugState: DebugState) {
        val isActive = sessionManager.isTrackingActive()
        if (isActive) {
            binding.textTrackingStatusMain.text = "Status Tracking: Aktif"
            binding.textTrackingStatusMain.setTextColor(0xFF198754.toInt())
            binding.cardTrackingStatus.setCardBackgroundColor(0xFFE8F5E9.toInt())
        } else {
            binding.textTrackingStatusMain.text = "Status Tracking: Non Aktif"
            binding.textTrackingStatusMain.setTextColor(0xFFDC3545.toInt())
            binding.cardTrackingStatus.setCardBackgroundColor(0xFFFFEBEE.toInt())
        }

        if (debugState.lastLatitude != null && debugState.lastLongitude != null) {
            binding.textLastGpsMain.text =
                "Lokasi terakhir: ${String.format("%.6f", debugState.lastLatitude)}, ${String.format("%.6f", debugState.lastLongitude)}"
        } else {
            binding.textLastGpsMain.text = "Lokasi terakhir: -"
        }

        if (debugState.lastTimestamp != null) {
            binding.textLastUpdateMain.text = "Update terakhir: ${debugState.lastTimestamp}"
        } else {
            binding.textLastUpdateMain.text = "Update terakhir: -"
        }
    }

    private fun setupMap() {
        val map = binding.mapView
        val provider = BuildConfig.MAPS_PROVIDER.lowercase()
        val tileKey = BuildConfig.MAPS_TILE_KEY
        if (provider == "maptiler" && tileKey.isNotBlank()) {
            val mapTiler = XYTileSource(
                "MapTiler",
                0,
                19,
                256,
                ".png?key=$tileKey",
                arrayOf("https://api.maptiler.com/maps/streets-v2/256/")
            )
            map.setTileSource(mapTiler)
        } else {
            map.setTileSource(TileSourceFactory.MAPNIK)
        }
        map.setMultiTouchControls(true)
        map.zoomController.setVisibility(CustomZoomButtonsController.Visibility.NEVER)
        map.controller.setZoom(5.0)
        map.controller.setCenter(GeoPoint(-2.5, 117.0))
    }

    private fun setupList() {
        binding.recyclerSegments.layoutManager = LinearLayoutManager(this)
        binding.recyclerSegments.adapter = SegmentAdapter(emptyList()) { segment ->
            val lat = segment.maxLatitude
            val lng = segment.maxLongitude
            if (lat != null && lng != null) {
                binding.mapView.controller.setZoom(16.0)
                binding.mapView.controller.animateTo(GeoPoint(lat, lng))
            }
        }
    }

    private fun load() {
        viewModel.load(startDate, endDate)
    }

    private fun updateDateLabel() {
        binding.textDateRange.text =
            if (startDate == endDate) startDate else "$startDate s/d $endDate"
    }

    private fun showDateRangePicker() {
        val cal = Calendar.getInstance()
        val parts = startDate.split("-")
        if (parts.size == 3) {
            cal.set(parts[0].toInt(), parts[1].toInt() - 1, parts[2].toInt())
        }

        DatePickerDialog(this, { _, y, m, d ->
            val picked = Calendar.getInstance().apply { set(y, m, d) }
            startDate = dateFormat.format(picked.time)
            endDate = startDate
            updateDateLabel()
            load()
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
    }

    private fun render(payload: WfhTrackingResponse) {
        binding.textEmployee.text = payload.employee.name
        binding.textSummary.text = buildSummaryText(payload)

        val adapter = binding.recyclerSegments.adapter as SegmentAdapter
        adapter.update(payload.segments)

        renderMap(payload)
    }

    private fun buildSummaryText(payload: WfhTrackingResponse): String {
        val s = payload.summary
        return listOf(
            "Peringatan (>2 KM): ${s.warning2kmCount}",
            "Pelanggaran (>5 KM): ${s.violation5kmCount}",
            "Durasi di rumah (WFH): ${s.homeStayMinutes} menit",
            "Durasi diam di lokasi lain: ${s.otherStayMinutes} menit",
            "Durasi perjalanan: ${s.travelMinutes} menit",
            "Total di luar rumah: ${s.outsideTotalMinutes} menit (termasuk perjalanan)",
            "Dianggap istirahat yang diperbolehkan: ${s.outsideAllowedBreakMinutes} menit",
            "Pelanggaran di luar lokasi WFH: ${s.outsideViolationMinutes} menit",
            "Persentase ketaatan disiplin WFH: ${s.obediencePercent}%"
        ).joinToString("\n")
    }

    private fun renderMap(payload: WfhTrackingResponse) {
        val map = binding.mapView

        pathLayer?.let { map.overlays.remove(it) }
        markerHome?.let { map.overlays.remove(it) }
        markerStart?.let { map.overlays.remove(it) }
        markerEnd?.let { map.overlays.remove(it) }
        homeCircle?.let { map.overlays.remove(it) }

        val points = payload.logs.map { GeoPoint(it.latitude, it.longitude) }
        if (points.isNotEmpty()) {
            val polyline = Polyline().apply {
                setPoints(points)
                outlinePaint.color = 0xFF0D6EFD.toInt()
                outlinePaint.strokeWidth = 6f
            }
            map.overlays.add(polyline)
            pathLayer = polyline

            val start = points.first()
            val end = points.last()

            markerStart = Marker(map).apply {
                position = start
                title = "Mulai"
                setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            }.also { map.overlays.add(it) }

            markerEnd = Marker(map).apply {
                position = end
                title = "Selesai"
                setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            }.also { map.overlays.add(it) }
        }

        val homeLat = payload.home.latitude
        val homeLng = payload.home.longitude
        if (homeLat != null && homeLng != null) {
            val homePoint = GeoPoint(homeLat, homeLng)
            markerHome = Marker(map).apply {
                position = homePoint
                title = "Rumah (WFH)"
                setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            }.also { map.overlays.add(it) }

            homeCircle = buildCircle(homePoint, payload.summary.radiusMeters).also { map.overlays.add(it) }
        }

        val focus = when {
            payload.logs.isNotEmpty() -> GeoPoint(payload.logs.last().latitude, payload.logs.last().longitude)
            homeLat != null && homeLng != null -> GeoPoint(homeLat, homeLng)
            else -> GeoPoint(-2.5, 117.0)
        }
        map.controller.setZoom(if (payload.logs.isNotEmpty()) 15.0 else 5.0)
        map.controller.setCenter(focus)
        map.invalidate()
    }

    private fun buildCircle(center: GeoPoint, radiusMeters: Double): Polygon {
        val polygon = Polygon()
        polygon.fillPaint.color = 0x22198754
        polygon.outlinePaint.color = 0xFF198754.toInt()
        polygon.outlinePaint.strokeWidth = 3f

        val points = ArrayList<GeoPoint>()
        val segments = 64
        val earthRadius = 6371000.0
        val latRad = Math.toRadians(center.latitude)
        val lngRad = Math.toRadians(center.longitude)
        val angDist = radiusMeters / earthRadius

        for (i in 0..segments) {
            val bearing = 2.0 * Math.PI * i / segments
            val lat2 = Math.asin(
                sin(latRad) * cos(angDist) + cos(latRad) * sin(angDist) * cos(bearing)
            )
            val lng2 = lngRad + Math.atan2(
                sin(bearing) * sin(angDist) * cos(latRad),
                cos(angDist) - sin(latRad) * sin(lat2)
            )
            points.add(GeoPoint(Math.toDegrees(lat2), Math.toDegrees(lng2)))
        }

        polygon.points = points
        return polygon
    }

    override fun onResume() {
        super.onResume()
        binding.mapView.onResume()
        startTrackingStatusRefresh()
    }

    override fun onPause() {
        super.onPause()
        binding.mapView.onPause()
        stopTrackingStatusRefresh()
    }

    private fun startTrackingStatusRefresh() {
        viewModel.refreshDebug()
        refreshTrackingStatusJob = lifecycleScope.launch {
            while (true) {
                viewModel.refreshDebug()
                delay(5000)
            }
        }
    }

    private fun stopTrackingStatusRefresh() {
        refreshTrackingStatusJob?.cancel()
        refreshTrackingStatusJob = null
    }

    private fun showMyLocation() {
        lifecycleScope.launch {
            try {
                val gpsHelper = GPSHelper(this@TrackingActivity)
                val location = gpsHelper.getLastKnownLocation()
                if (location != null) {
                    val geoPoint = GeoPoint(location.latitude, location.longitude)
                    
                    // Remove old my location marker if exists
                    markerMyLocation?.let { binding.mapView.overlays.remove(it) }
                    
                    // Add new my location marker
                    markerMyLocation = Marker(binding.mapView).apply {
                        position = geoPoint
                        title = "Posisi Saya"
                        setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                        icon = resources.getDrawable(android.R.drawable.ic_menu_mylocation, null)
                    }.also { binding.mapView.overlays.add(it) }
                    
                    // Zoom and animate to the location
                    binding.mapView.controller.setZoom(16.0)
                    binding.mapView.controller.animateTo(geoPoint)
                    binding.mapView.invalidate()
                    
                    Toast.makeText(this@TrackingActivity, "Berhasil menemukan posisi Anda", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this@TrackingActivity, "Gagal mendapatkan lokasi", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(this@TrackingActivity, "Gagal mendapatkan lokasi: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private class SegmentAdapter(
        private var items: List<WfhTrackingSegment>,
        private val onClick: (WfhTrackingSegment) -> Unit
    ) : RecyclerView.Adapter<SegmentViewHolder>() {

        override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int): SegmentViewHolder {
            val tv = android.widget.TextView(parent.context).apply {
                setPadding(24, 16, 24, 16)
                textSize = 13f
            }
            return SegmentViewHolder(tv)
        }

        override fun onBindViewHolder(holder: SegmentViewHolder, position: Int) {
            val item = items[position]
            val title = listOfNotNull(item.severity, item.maxDistanceLabel).joinToString(" - ").ifBlank { "Sesi" }
            val place = item.nearestPlace ?: "-"
            val time = (item.startDatetime ?: "-") + " s/d " + (item.endDatetime ?: "-")
            val dur = item.durationLabel ?: "-"
            (holder.itemView as android.widget.TextView).text =
                "$title\n$time\nDurasi: $dur\nLokasi: $place"
            holder.itemView.setOnClickListener { onClick(item) }
        }

        override fun getItemCount(): Int = items.size

        fun update(newItems: List<WfhTrackingSegment>) {
            items = newItems
            notifyDataSetChanged()
        }
    }

    private class SegmentViewHolder(view: android.view.View) : RecyclerView.ViewHolder(view)
}

