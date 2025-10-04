package mg.a.courdjetoack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dagger.hilt.android.AndroidEntryPoint
import mg.a.courdjetoack.component.NavigationBarComponent
import java.util.Calendar
import kotlinx.coroutines.delay
import mg.a.courdjetoack.Screen.activation.ActivationScreen
import mg.a.courdjetoack.Screen.activation.ActivationViewModel
import mg.a.courdjetoack.Screen.alarm.AlarmScreen
import mg.a.courdjetoack.Screen.chrono.ChronoScreen
import mg.a.courdjetoack.Screen.horlogeFrame
import mg.a.courdjetoack.Screen.minuteur.MinuteurScreen
import mg.a.courdjetoack.ui.theme.CourdJetoackTheme
import java.util.Locale

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MainViewModel = viewModel()
            val activationVM: ActivationViewModel = viewModel(factory = ViewModelProvider.AndroidViewModelFactory(application))
            val currentRoute by viewModel.currentRoute.collectAsState()
            val navController = rememberNavController()
            val isActivated by activationVM.isActivated.collectAsState()
            var hour by remember { mutableStateOf("00") }
            var minute by remember { mutableStateOf("00") }
            var second by remember { mutableStateOf("00") }
            var amOrPm by remember { mutableStateOf("AM") }
            var country by remember { mutableStateOf(Locale.getDefault().displayCountry) }

            LaunchedEffect(Unit) {
                while (true) {
                    val cal = Calendar.getInstance()
                    hour = String.format("%02d", cal.get(Calendar.HOUR))
                    minute = String.format("%02d", cal.get(Calendar.MINUTE))
                    second = String.format("%02d", cal.get(Calendar.SECOND))
                    amOrPm = if (cal.get(Calendar.AM_PM) == Calendar.AM) "AM" else "PM"
                    delay(1000)
                }
            }

            CourdJetoackTheme {
                if (!isActivated) {
                    ActivationScreen { input ->
                        if (activationVM.validateKey(input)) activationVM.activateApp()
                    }
                } else {
                    Scaffold(
                        bottomBar = {
                            NavigationBarComponent(navController, currentRoute) { route ->
                                viewModel.updateCurrentRoute(route)
                            }
                        },
                        content = { paddingValues ->
                            Column(
                                modifier = Modifier
                                    .padding(paddingValues)
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color(0xFF2D1B69),
                                                Color(0xFF1F1347),
                                                Color(0xFF0D0221)
                                            )
                                        )
                                    )
                            ) {
                                NavGraphFrame(
                                    navController = navController,
                                    hour = hour.toInt(),
                                    minute = minute.toInt(),
                                    second = second.toInt(),
                                    amOrPm = amOrPm,
                                    country = country
                                )
                            }
                        }
                    )
                }
            }
        }
    }
}


@Composable
fun NavGraphFrame(
    navController: NavHostController,
    hour: Int,
    minute: Int,
    second: Int,
    amOrPm: String,
    country: String,
) {
    NavHost(navController = navController, startDestination = "horloge") {
        composable("horloge") { horlogeFrame(hour, minute, second, amOrPm, country) }
        composable("chrono") { ChronoScreen()}
        composable("alarm") { AlarmScreen() }
        composable("minuteur") { MinuteurScreen()}
    }
}