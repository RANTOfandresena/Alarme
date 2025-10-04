package mg.a.courdjetoack.service

import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.media.Ringtone
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.os.VibrationEffect
import android.os.Vibrator
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mg.a.courdjetoack.MainActivity
import mg.a.courdjetoack.R
import mg.a.courdjetoack.service.AlarmCheckService.Companion.ALARM_CHANNEL_ID
import java.time.LocalTime
import java.time.temporal.ChronoUnit
import java.util.Calendar
import mg.a.courdjetoack.Repository.AlarmRepository
import mg.a.courdjetoack.data.entities.Alarm
import mg.a.courdjetoack.service.AlarmReceiver.Companion.ACTION_DISMISS
import mg.a.courdjetoack.service.AlarmReceiver.Companion.ACTION_SNOOZE
import mg.a.courdjetoack.service.AlarmReceiver.Companion.EXTRA_ALARM_ID
import mg.a.courdjetoack.service.NotificationDismissedReceiver.Companion.ACTION_NOTIFICATION_DISMISSED
import mg.a.courdjetoack.utils.AlarmSoundManager

@RequiresApi(Build.VERSION_CODES.O)
class AlarmWorker(
    private val context: Context,
    private val alarmRepository: AlarmRepository,
    private val notificationManager: NotificationManager
) {
    private var isChecking = false
    private val handler = Handler(Looper.getMainLooper())
    private var scope = CoroutineScope(Dispatchers.IO)
    private val checkRunnable = object : Runnable {
        override fun run() {
            if (isChecking) {
                scope.launch {
                    checkAlarms()
                }
                handler.postDelayed(this, 60000)
            }
        }
    }

    fun startChecking() {
        if (!isChecking) {
            isChecking = true
            scope.launch {
                checkAlarms()
            }
            handler.postDelayed(checkRunnable, 60000)
        }
    }

    fun stopChecking() {
        isChecking = false
        handler.removeCallbacks(checkRunnable)
    }


    private suspend fun checkAlarms() {
        val currentTime = LocalTime.now()
        val currentDay = getCurrentDayAbbreviation()

        alarmRepository.getEnabledAlarms().forEach { alarm ->
            if (shouldTriggerAlarm(alarm, currentTime, currentDay)) {
                triggerAlarm(alarm)
            }
        }
    }

    private fun shouldTriggerAlarm(alarm: Alarm, currentTime: LocalTime, currentDay: String): Boolean {
        val alarmTime = LocalTime.of(alarm.hour, alarm.minute)
        val timeDifference = ChronoUnit.MINUTES.between(alarmTime, currentTime)

        return timeDifference in 0..1 &&
                alarm.days.contains(currentDay) &&
                alarm.isEnabled
    }

    private fun getCurrentDayAbbreviation(): String {
        return when (Calendar.getInstance().get(Calendar.DAY_OF_WEEK)) {
            Calendar.MONDAY -> "L"
            Calendar.TUESDAY -> "M"
            Calendar.WEDNESDAY -> "M"
            Calendar.THURSDAY -> "J"
            Calendar.FRIDAY -> "V"
            Calendar.SATURDAY -> "S"
            Calendar.SUNDAY -> "D"
            else -> "L"
        }
    }

    private fun triggerAlarm(alarm: Alarm) {
        showNotification(alarm)
        playAlarmSound(alarm)
    }

    private fun showNotification(alarm: Alarm) {
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        val base = alarm.id.hashCode()

        val pendingIntent = PendingIntent.getActivity(
            context, base, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val snoozeIntent = Intent(context, AlarmReceiver::class.java).apply {
            action = ACTION_SNOOZE
            putExtra(EXTRA_ALARM_ID, alarm.id)
        }
        val snoozePendingIntent = PendingIntent.getBroadcast(
            context, base + 1, snoozeIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val dismissIntent = Intent(context, AlarmReceiver::class.java).apply {
            action = ACTION_DISMISS
            putExtra(EXTRA_ALARM_ID, alarm.id)
        }
        val dismissPendingIntent = PendingIntent.getBroadcast(
            context, base + 2, dismissIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val dismissNotificationIntent = Intent(context, NotificationDismissedReceiver::class.java).apply {
            action = ACTION_NOTIFICATION_DISMISSED
            putExtra(EXTRA_ALARM_ID, alarm.id)
        }
        val pendingDismissNotificationIntent = PendingIntent.getBroadcast(
            context, base + 3, dismissNotificationIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(context, ALARM_CHANNEL_ID)
            .setContentTitle(alarm.label)
            .setContentText("Il est ${alarm.time}")
            .setSmallIcon(R.drawable.ic_outline_alarm_24)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setOngoing(true)
            .addAction(R.drawable.ic_outline_alarm_access_time_24, "Reporter (5min)", snoozePendingIntent)
            .addAction(R.drawable.ic_close, "Arrêter", dismissPendingIntent)
            .setDeleteIntent(pendingDismissNotificationIntent)
            .build()

        notificationManager.notify(base, notification)
    }
    private fun playAlarmSound(alarm: Alarm) {
        val soundUri = getAlarmSoundUri(alarm.ringtone)
        AlarmSoundManager.play(context, soundUri, alarm.vibrate)
    }

    fun stopAlarm() {
        AlarmSoundManager.stop()
    }

    private fun getAlarmSoundUri(ringtoneName: String): Uri {
        return if (ringtoneName == "Default") {
            RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
        } else {
            RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
        }
    }
}