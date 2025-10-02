package mg.a.courdjetoack.Screen.alarm

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.UUID

data class Alarm(
    val id: String = UUID.randomUUID().toString(),
    val time: String,
    val hour: Int,
    val minute: Int,
    val label: String = "Alarme",
    val isEnabled: Boolean = true,
    val days: List<String> = listOf("L", "M", "M", "J", "V", "S", "D"),
    val ringtone: String = "Default",
    val vibrate: Boolean = true,
    val snooze: Boolean = true
)

class AlarmViewModel : ViewModel() {
    private val _alarms = MutableStateFlow<List<Alarm>>(emptyList())
    val alarms: StateFlow<List<Alarm>> = _alarms.asStateFlow()

    init {
        addSampleAlarms()
    }

    private fun addSampleAlarms() {
        _alarms.value = listOf(
            Alarm(
                time = "07:00",
                hour = 7,
                minute = 0,
                label = "Réveil",
                isEnabled = true,
                days = listOf("L", "M", "M", "J", "V")
            ),
            Alarm(
                time = "12:30",
                hour = 12,
                minute = 30,
                label = "Déjeuner",
                isEnabled = false,
                days = listOf("L", "M", "M", "J", "V")
            )
        )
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

        _alarms.value = (_alarms.value + newAlarm).sortedBy { it.hour * 60 + it.minute }
    }

    fun toggleAlarm(alarmId: String) {
        _alarms.value = _alarms.value.map { alarm ->
            if (alarm.id == alarmId) {
                alarm.copy(isEnabled = !alarm.isEnabled)
            } else {
                alarm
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
}