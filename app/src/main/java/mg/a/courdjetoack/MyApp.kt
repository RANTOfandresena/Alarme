package mg.a.courdjetoack

import android.app.Application
import android.os.Build
import androidx.annotation.RequiresApi
import dagger.hilt.android.HiltAndroidApp
import mg.a.courdjetoack.service.AlarmCheckService

@HiltAndroidApp
@RequiresApi(Build.VERSION_CODES.O)
class MyApp : Application() {

    override fun onCreate() {
        super.onCreate()
        AlarmCheckService.startService(this)
    }
}