package mg.a.courdjetoack.Screen.alarm

import android.content.Context
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Entity
import androidx.room.PrimaryKey
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mg.a.courdjetoack.Repository.AlarmRepository
import mg.a.courdjetoack.data.entities.Alarm
import mg.a.courdjetoack.service.AlarmCheckService
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.UUID
import javax.inject.Inject


@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class AlarmViewModel @Inject constructor(
    private val alarmRepository: AlarmRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {
    private val _alarms = MutableStateFlow<List<Alarm>>(emptyList())
    val alarms: StateFlow<List<Alarm>> = _alarms.asStateFlow()

    init {
        viewModelScope.launch {
            loadAlarms()
        }
        startAlarmService()
    }


    private fun startAlarmService() {
        try {
            AlarmCheckService.startService(context)
        } catch (e: Exception) {
            Log.e("AlarmViewModel", "Erreur lors du démarrage du service", e)
        }
    }

    private suspend fun loadAlarms() {
        _alarms.value = alarmRepository.getAlarms()
    }


    fun addAlarm(hour: Int, minute: Int, label: String = "Alarme") {
        val timeString = String.format("%02d:%02d", hour, minute)
        val newAlarm = Alarm(
            time = timeString,
            hour = hour,
            minute = minute,
            label = label,
            isEnabled = true
        )
        viewModelScope.launch {
            alarmRepository.insertAlarm(newAlarm)
        }

        _alarms.value = (_alarms.value + newAlarm).sortedBy { it.hour * 60 + it.minute }
    }

    fun toggleAlarm(alarmId: String) {
        val alarmToToggle = _alarms.value.find { it.id == alarmId }
        if (alarmToToggle != null) {
            viewModelScope.launch {
                alarmRepository.updateAlarm(alarmToToggle.copy(isEnabled = !alarmToToggle.isEnabled))
                _alarms.value = _alarms.value.map { alarm ->
                    if (alarm.id == alarmId) {
                        alarm.copy(isEnabled = !alarm.isEnabled)
                    } else {
                        alarm
                    }
                }
            }
        }
    }

    fun deleteAlarm(alarmId: String) {
        _alarms.value = _alarms.value.filter { it.id != alarmId }
    }

    fun updateAlarm(alarmId: String, newAlarm: Alarm) {
        _alarms.value = _alarms.value.map { alarm ->
            if (alarm.id == alarmId) {
                newAlarm.copy(id = alarmId)
            } else {
                alarm
            }
        }
    }

    fun setAlarmLabel(alarmId: String, label: String) {
        _alarms.value = _alarms.value.map { alarm ->
            if (alarm.id == alarmId) {
                alarm.copy(label = label)
            } else {
                alarm
            }
        }
    }

    fun setAlarmDays(alarmId: String, days: List<String>) {
        _alarms.value = _alarms.value.map { alarm ->
            if (alarm.id == alarmId) {
                alarm.copy(days = days)
            } else {
                alarm
            }
        }
    }

    fun setAlarmRingtone(alarmId: String, ringtone: String) {
        _alarms.value = _alarms.value.map { alarm ->
            if (alarm.id == alarmId) {
                alarm.copy(ringtone = ringtone)
            } else {
                alarm
            }
        }
    }

    fun toggleVibrate(alarmId: String) {
        _alarms.value = _alarms.value.map { alarm ->
            if (alarm.id == alarmId) {
                alarm.copy(vibrate = !alarm.vibrate)
            } else {
                alarm
            }
        }
    }

    fun toggleSnooze(alarmId: String) {
        _alarms.value = _alarms.value.map { alarm ->
            if (alarm.id == alarmId) {
                alarm.copy(snooze = !alarm.snooze)
            } else {
                alarm
            }
        }
    }

    fun getNextAlarm(): Alarm? {
        val enabledAlarms = _alarms.value.filter { it.isEnabled }
        if (enabledAlarms.isEmpty()) return null

        val now = LocalTime.now()
        val currentMinutes = now.hour * 60 + now.minute

        // Trouver la prochaine alarme aujourd'hui
        val todayAlarm = enabledAlarms
            .filter { (it.hour * 60 + it.minute) > currentMinutes }
            .minByOrNull { it.hour * 60 + it.minute }

        // Si aucune alarme aujourd'hui, retourner la première alarme de demain
        return todayAlarm ?: enabledAlarms.minByOrNull { it.hour * 60 + it.minute }
    }

    fun getTimeUntilNextAlarm(): String? {
        val nextAlarm = getNextAlarm() ?: return null
        val now = LocalTime.now()
        val currentMinutes = now.hour * 60 + now.minute
        val alarmMinutes = nextAlarm.hour * 60 + nextAlarm.minute

        val diffMinutes = if (alarmMinutes > currentMinutes) {
            alarmMinutes - currentMinutes
        } else {
            (24 * 60) - currentMinutes + alarmMinutes
        }

        val hours = diffMinutes / 60
        val minutes = diffMinutes % 60

        return when {
            hours == 0 -> "dans $minutes min"
            minutes == 0 -> "dans $hours h"
            else -> "dans $hours h $minutes min"
        }
    }

    fun clearAllAlarms() {
        _alarms.value = emptyList()
    }

    fun disableAllAlarms() {
        _alarms.value = _alarms.value.map { it.copy(isEnabled = false) }
    }

    fun enableAllAlarms() {
        _alarms.value = _alarms.value.map { it.copy(isEnabled = true) }
    }

    override fun onCleared() {
        super.onCleared()
    }
}