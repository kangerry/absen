package com.absensi.app.ui.tracking

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.absensi.app.data.model.WfhTrackingResponse
import com.absensi.app.data.repository.AbsensiRepository
import com.absensi.app.ui.BaseViewModel
import com.absensi.app.utils.DebugState
import com.absensi.app.utils.DebugStore

class TrackingViewModel(
    private val repository: AbsensiRepository,
    private val sessionManager: com.absensi.app.utils.SessionManager
) : BaseViewModel() {

    data class State(
        val loading: Boolean = false,
        val payload: WfhTrackingResponse? = null,
        val errorMessage: String? = null
    )

    private val _state = MutableLiveData(State())
    val state: LiveData<State> = _state

    private val _debugState = MutableLiveData<DebugState>()
    val debugState: LiveData<DebugState> = _debugState

    fun load(startDate: String, endDate: String) {
        _state.postValue(_state.value?.copy(loading = true, errorMessage = null) ?: State(loading = true))
        launchIO {
            val res = runCatching { repository.getWfhTracking(startDate, endDate) }
            val payload = res.getOrNull()
            val err = res.exceptionOrNull()?.message
            _state.postValue(
                State(
                    loading = false,
                    payload = payload,
                    errorMessage = if (payload == null) (err ?: "Gagal memuat data tracking") else null
                )
            )
        }
    }

    fun refreshDebug() {
        _debugState.value = DebugStore.getState()
    }
}
