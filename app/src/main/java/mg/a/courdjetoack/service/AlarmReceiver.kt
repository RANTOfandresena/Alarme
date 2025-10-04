package mg.a.courdjetoack.service

import android.annotation.SuppressLint
import android.app.AlarmManager
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import mg.a.courdjetoack.R
import mg.a.courdjetoack.service.AlarmCheckService.Companion.ALARM_CHANNEL_ID
import mg.a.courdjetoack.utils.AlarmSoundManager

@RequiresApi(Build.VERSION_CODES.O)
class AlarmReceiver : BroadcastReceiver() {


    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            ACTION_SNOOZE -> {
                Log.e("eeeeeee","arreeee")
                AlarmSoundManager.stop()
                val alarmId = intent.getStringExtra(EXTRA_ALARM_ID)
                alarmId?.let { snoozeAlarm(context, it) }
            }
            ACTION_DISMISS -> {
                Log.e("eeeeeee","arreee111e")
                AlarmSoundManager.stop()
                val alarmId = intent.getStringExtra(EXTRA_ALARM_ID)
                alarmId?.let { dismissAlarm(context, it) }
            }
            Intent.ACTION_BOOT_COMPLETED -> {
                // Redémarrer le service au boot
                AlarmCheckService.startService(context)
            }
        }
    }

    @SuppressLint("ServiceCast")
    private fun snoozeAlarm(context: Context, alarmId: String) {

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancel(alarmId.hashCode())


        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val snoozeIntent = Intent(context, AlarmReceiver::class.java).apply {
            action = ACTION_ALARM_TRIGGER
            putExtra(EXTRA_ALARM_ID, alarmId)
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            alarmId.hashCode(),
            snoozeIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val triggerTime = System.currentTimeMillis() + 5 * 60 * 1000 // 5 minutes

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            alarmManager.setExactAndAllowWhileIdle(
                AlarmManager.RTC_WAKEUP,
                triggerTime,
                pendingIntent
            )
        } else {
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent)
        }

        // Montrer une notification de snooze
        showSnoozeNotification(context, alarmId)
    }

    private fun dismissAlarm(context: Context, alarmId: String) {
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancel(alarmId.hashCode())
    }

    private fun showSnoozeNotification(context: Context, alarmId: String) {
        val notification = NotificationCompat.Builder(context, ALARM_CHANNEL_ID)
            .setContentTitle("Alarme reportée")
            .setContentText("L'alarme sonnera dans 5 minutes")
            .setSmallIcon(R.drawable.ic_outline_alarm_24)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()

        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.notify(alarmId.hashCode() + 1, notification)
    }

    companion object {
        const val ACTION_SNOOZE = "action_snooze"
        const val ACTION_DISMISS = "action_dismiss"
        const val ACTION_ALARM_TRIGGER = "action_alarm_trigger"
        const val EXTRA_ALARM_ID = "extra_alarm_id"
    }
}

