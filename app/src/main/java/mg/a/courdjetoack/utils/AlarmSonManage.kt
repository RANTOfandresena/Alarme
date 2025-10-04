package mg.a.courdjetoack.utils

import android.content.Context
import android.media.Ringtone
import android.media.RingtoneManager
import android.net.Uri
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.util.Log
import androidx.annotation.RequiresApi

@RequiresApi(Build.VERSION_CODES.O)
object AlarmSoundManager {
    private var ringtone: Ringtone? = null
    private var vibrator: Vibrator? = null
    private var vibrationEffect: VibrationEffect? = null


    fun play(context: Context, soundUri: Uri, vibrate: Boolean) {
        stop()

        ringtone = RingtoneManager.getRingtone(context, soundUri)
        ringtone?.play()

        if (vibrate) {
            vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
            vibrator?.let {
                if (it.hasVibrator()) {
                    vibrationEffect = VibrationEffect.createWaveform(longArrayOf(0, 1000, 500, 1000), 0)
                    it.vibrate(vibrationEffect)
                }
            }
        }
    }

    fun stop() {

        try {
            ringtone?.stop()
            Log.e("eeeeeee","son ok")
        } catch (e: Exception) {
            Log.e("eeeeeee",e.message.toString())
        }
        ringtone = null

        try {
            vibrator?.cancel()
            Log.e("eeeeeee","vib ok")
        } catch (e: Exception) {
            Log.e("eeeeeee",e.message.toString())
        }
        vibrator = null
        vibrationEffect = null
    }
}