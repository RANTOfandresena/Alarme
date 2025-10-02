package mg.a.courdjetoack.Screen.chrono

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role.Companion.Image
import mg.a.courdjetoack.R
import mg.a.courdjetoack.ui.theme.AnalogClockInnerBoxColor
import mg.a.courdjetoack.ui.theme.AnalogClockOuterBoxColor
import mg.a.courdjetoack.ui.theme.AnalogClockOuterBoxShadow2
import mg.a.courdjetoack.ui.theme.OnBackgroundColor
import mg.a.courdjetoack.ui.theme.OnSurfaceVariantColor
import mg.a.courdjetoack.ui.theme.PrimaryColor
import mg.a.courdjetoack.ui.theme.SecondaryContainerColor
import mg.a.courdjetoack.ui.theme.SurfaceColor

@Composable
fun ChronoScreen(viewModel: ChronoViewModel = viewModel()) {
    val totalMillis by viewModel.totalMillis
    val isRunning by viewModel.isRunning
    val laps = viewModel.laps

    val seconds = (totalMillis / 1000) % 60
    val minutes = (totalMillis / 60000)
    val tenths = (totalMillis % 1000) / 100

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(40.dp))

        Box(
            modifier = Modifier
                .size(110.dp)
                .shadow(10.dp, shape = CircleShape, ambientColor = AnalogClockOuterBoxShadow2)
                .background(AnalogClockOuterBoxColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = String.format("%02d:%02d.%01d", minutes, seconds, tenths),
                style = MaterialTheme.typography.labelLarge.copy(color = OnBackgroundColor)
            )
        }

        Spacer(Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {



            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {

                FloatingActionButton(
                    onClick = { if (isRunning) viewModel.stopChrono() else viewModel.startChrono() },
                    containerColor = if (isRunning) SecondaryContainerColor else PrimaryColor
                ) {
                    Icon(
                        painter = painterResource(
                            id = if (isRunning) R.drawable.ic_pause else R.drawable.ic_play
                        ),
                        contentDescription = null,
                        tint = Color.White
                    )
                }

                FloatingActionButton(
                    onClick = { if (isRunning) viewModel.addLap() else viewModel.resetChrono() },
                    containerColor = OnSurfaceVariantColor
                ) {
                    Icon(
                        imageVector = if (isRunning)
                            Icons.Filled.Add
                        else
                            Icons.Filled.Refresh,
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        // LISTE DES TOURS
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(16.dp)
        ) {
            items(laps) { lap ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = AnalogClockInnerBoxColor),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Text(
                        text = lap,
                        modifier = Modifier.padding(12.dp),
                        style = MaterialTheme.typography.bodyMedium.copy(color = OnSurfaceVariantColor)
                    )
                }
            }
        }
    }
}