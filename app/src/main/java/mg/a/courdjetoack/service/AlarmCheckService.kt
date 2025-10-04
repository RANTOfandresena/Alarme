package mg.a.courdjetoack.service

import android.annotation.SuppressLint
import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.annotation.RequiresApi
import androidx.core.app.NotificationCompat
import mg.a.courdjetoack.R
import mg.a.courdjetoack.Repository.AlarmRepository
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
@AndroidEntryPoint
class AlarmCheckService : Service() {
    @Inject
    lateinit var alarmRepository: AlarmRepository
    private val notificationManager by lazy {
        getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    }

    private lateinit var worker: AlarmWorker

    override fun onCreate() {
        super.onCreate()
        createNotificationChannel()
        worker = AlarmWorker(this, alarmRepository, notificationManager)
    }


    @SuppressLint("ForegroundServiceType")
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(NOTIFICATION_ID, createForegroundNotification())
        worker.startChecking()
        return START_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        worker.stopChecking()
        super.onDestroy()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                ALARM_CHANNEL_ID,
                "Alarmes",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications d'alarme"
                enableLights(true)
                lightColor = Color.RED
                enableVibration(false)
                setSound(null, null)
            }
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun createForegroundNotification(): Notification {
        return NotificationCompat.Builder(this, ALARM_CHANNEL_ID)
            .setContentTitle("Service d'alarme actif")
            .setContentText("Surveillance des alarmes en cours")
            .setSmallIcon(R.drawable.ic_outline_timer_24)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }

    companion object {
        const val NOTIFICATION_ID = 1
        const val ALARM_CHANNEL_ID = "alarm_channel"

        fun startService(context: Context) {
            val intent = Intent(context, AlarmCheckService::class.java)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(intent)
            } else {
                context.startService(intent)
            }
        }

        fun stopService(context: Context) {
            val intent = Intent(context, AlarmCheckService::class.java)
            context.stopService(intent)
        }
    }
}