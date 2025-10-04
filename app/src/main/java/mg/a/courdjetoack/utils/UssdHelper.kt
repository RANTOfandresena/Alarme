package mg.a.courdjetoack.utils

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.telephony.TelephonyManager
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class UssdHelper(private val context: Context, private val telephonyManager: TelephonyManager) {

    private val handler = Handler(Looper.getMainLooper())

    interface UssdResponseCallback {
        fun onReceiveUssdResponse(response: String)
        fun onReceiveUssdResponseFailed(errorMessage: String)
    }

    fun callUssdCode(ussdCode: String, callback: UssdResponseCallback) {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            Log.e("USSD", "Permission CALL_PHONE non accordée")
            return
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            telephonyManager.sendUssdRequest(ussdCode, object : TelephonyManager.UssdResponseCallback() {
                override fun onReceiveUssdResponse(telephonyManager: TelephonyManager, request: String, response: CharSequence) {
                    callback.onReceiveUssdResponse(response.toString())
                }

                override fun onReceiveUssdResponseFailed(telephonyManager: TelephonyManager, request: String, failureCode: Int) {
                    val errorMessage = when (failureCode) {
                        TelephonyManager.USSD_RETURN_FAILURE -> "Échec général|$request|"
                        else -> "Erreur inconnue: $failureCode"
                    }
                    callback.onReceiveUssdResponseFailed(errorMessage)
                }
            }, handler)
        } else {
            Log.e("USSD", "API non supportée sur cette version Android")
            callback.onReceiveUssdResponseFailed("API non supportée sur cette version Android")
        }
    }
}


/*val telephonyManager = context.getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager
val ussdHelper = UssdHelper(context, telephonyManager)

ussdHelper.callUssdCode("#359*63#" ,{
override fun onReceiveUssdResponse(response: String) {
    Log.e("USSD", "Réponse reçue: $response")
}

override fun onReceiveUssdResponseFailed(errorMessage: String) {
    Log.e("USSD", "Échec: $errorMessage")
}
})

<uses-feature
        android:name="android.hardware.telephony"
        android:required="false" />

    <uses-permission android:name="android.permission.VIBRATE" />
    <uses-permission android:name="android.permission.CALL_PHONE" />
    <uses-permission android:name="android.permission.READ_PHONE_STATE" />



private lateinit var telephonyManager: TelephonyManager
private lateinit var handler: Handler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        telephonyManager = getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager
        handler = Handler(Looper.getMainLooper())
@RequiresApi(Build.VERSION_CODES.O)
    private fun callUssdCode(ussdCode: String) {
        // Vérification de la permission
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CALL_PHONE
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // Demander la permission
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.CALL_PHONE),
                123
            )
            return
        }

        // Vérification de la version Android (API 26+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            telephonyManager.sendUssdRequest(
                ussdCode,
                object : TelephonyManager.UssdResponseCallback() {
                    override fun onReceiveUssdResponse(
                        telephonyManager: TelephonyManager,
                        request: String,
                        response: CharSequence
                    ) {
                        // Requête USSD réussie
                        val ussdResponse: String = response.toString()

                        // Utilisez la réponse ici
                        Log.e("USSD", "Réponse reçue: $ussdResponse")

                        // Stocker dans une variable ou base de données
                        //saveUssdResponse(ussdResponse)
                    }

                    override fun onReceiveUssdResponseFailed(
                        telephonyManager: TelephonyManager,
                        request: String,
                        failureCode: Int
                    ) {
                        // Gestion des erreurs
                        val errorMessage = when (failureCode) {
                            TelephonyManager.USSD_RETURN_FAILURE -> "Échec général|"+request+"|"
                            //TelephonyManager.USSD_ERROR_SERVICE_UNAVAILABLE -> "Service indisponible"
                            else -> "Erreur inconnue: $failureCode"
                        }
                        Log.e("USSD", "Échec: $errorMessage")
                    }
                },
                handler
            )
        } else {
            // Gestion pour les versions Android < 8.0
            Log.e("USSD", "API non supportée sur cette version Android")
        }
    }
 */
