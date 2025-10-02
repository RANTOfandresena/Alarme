package mg.a.courdjetoack.Screen.chrono

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf

class ChronoViewModel : ViewModel() {

    private var chronoJob: Job? = null

    private var _totalMillis = mutableStateOf(0L)
    val totalMillis: State<Long> = _totalMillis

    private var _isRunning = mutableStateOf(false)
    val isRunning: State<Boolean> = _isRunning

    private var _laps = mutableStateListOf<String>()
    val laps: List<String> = _laps

    fun startChrono() {
        if (_isRunning.value) return
        _isRunning.value = true
        chronoJob = viewModelScope.launch {
            while (_isRunning.value) {
                delay(100)
                _totalMillis.value += 100
            }
        }
    }

    fun stopChrono() {
        _isRunning.value = false
        chronoJob?.cancel()
    }

    fun resetChrono() {
        stopChrono()
        _totalMillis.value = 0
        _laps.clear()
    }

    fun addLap() {
        val formattedTime = formatTime(_totalMillis.value)
        _laps.add("Tour ${_laps.size + 1} : $formattedTime")
    }

    private fun formatTime(ms: Long): String {
        val seconds = (ms / 1000) % 60
        val minutes = (ms / 60000)
        val tenths = (ms % 1000) / 100 // Dixième de seconde
        return String.format("%02d:%02d.%01d", minutes, seconds, tenths)
    }
}