package mg.a.courdjetoack.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import mg.a.courdjetoack.utils.AlarmSoundManager

class NotificationDismissedReceiver : BroadcastReceiver() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onReceive(context: Context, intent: Intent?) {
        when (intent?.action) {
            ACTION_NOTIFICATION_DISMISSED -> {
                AlarmSoundManager.stop()

            }
        }
    }
    companion object {
        const val ACTION_NOTIFICATION_DISMISSED = "ACTION_NOTIFICATION_DISMISSED"
    }
}