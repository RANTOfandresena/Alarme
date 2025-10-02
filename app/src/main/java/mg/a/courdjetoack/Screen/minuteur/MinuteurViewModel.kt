package mg.a.courdjetoack.Screen.minuteur

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MinuteurViewModel : ViewModel() {
    private val _timeLeft = MutableStateFlow(300)
    val timeLeft: StateFlow<Int> = _timeLeft.asStateFlow()

    private val _totalTime = MutableStateFlow(300)
    val totalTime: StateFlow<Int> = _totalTime.asStateFlow()

    private val _isRunning = MutableStateFlow(false)
    val isRunning: StateFlow<Boolean> = _isRunning.asStateFlow()

    private val _isPaused = MutableStateFlow(false)
    val isPaused: StateFlow<Boolean> = _isPaused.asStateFlow()

    private var timerJob: Job? = null

    fun start() {
        if (_timeLeft.value <= 0) return

        _isRunning.value = true
        _isPaused.value = false
        _totalTime.value = _timeLeft.value

        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (_timeLeft.value > 0 && _isRunning.value && !_isPaused.value) {
                delay(1000L)
                _timeLeft.value--

                if (_timeLeft.value == 0) {
                    onTimerComplete()
                }
            }
        }
    }

    fun pauseResume() {
        if (_isRunning.value) {
            _isPaused.value = !_isPaused.value

            if (!_isPaused.value) {
                timerJob = viewModelScope.launch {
                    while (_timeLeft.value > 0 && _isRunning.value && !_isPaused.value) {
                        delay(1000L)
                        _timeLeft.value--

                        if (_timeLeft.value == 0) {
                            onTimerComplete()
                        }
                    }
                }
            } else {
                timerJob?.cancel()
            }
        }
    }

    fun stop() {
        timerJob?.cancel()
        _isRunning.value = false
        _isPaused.value = false
        _timeLeft.value = _totalTime.value
    }

    fun reset() {
        timerJob?.cancel()
        _isRunning.value = false
        _isPaused.value = false
        _timeLeft.value = 300 // Retour à 5 minutes
        _totalTime.value = 300
    }

    fun addTime(seconds: Int) {
        if (!_isRunning.value) {
            _timeLeft.value += seconds
            if (_timeLeft.value < 0) _timeLeft.value = 0
            if (_timeLeft.value > 5999) _timeLeft.value = 5999 // Max 99:59
        }
    }

    fun subtractTime(seconds: Int) {
        if (!_isRunning.value) {
            _timeLeft.value -= seconds
            if (_timeLeft.value < 0) _timeLeft.value = 0
        }
    }

    fun formatTime(seconds: Int): String {
        val mins = seconds / 60
        val secs = seconds % 60
        return String.format("%02d:%02d", mins, secs)
    }

    private fun onTimerComplete() {
        _isRunning.value = false
        _isPaused.value = false
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}