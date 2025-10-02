package mg.a.courdjetoack.component

import android.util.Log
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import mg.a.courdjetoack.R
import mg.a.courdjetoack.ui.theme.NavigationBarColor

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import mg.a.courdjetoack.ui.theme.NavigationBarShadowColor

@Composable
fun NavigationBarComponent(navController: NavHostController, currentRoute: String, onRouteChange: (String) -> Unit) {
    NavigationBar(
        modifier = Modifier
            .clip(RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp))
            .drawBehind {
                val shadowColor = NavigationBarShadowColor
                val shadowOffsetX = (0).dp.toPx()
                val shadowOffsetY = (-5).dp.toPx()
                val shadowBlurRadius = 50.dp.toPx()
                drawRect(
                    color = shadowColor,
                    topLeft = Offset(x = shadowOffsetX, y = shadowOffsetY),
                    size = Size(width = size.width + shadowBlurRadius, height = size.height + shadowBlurRadius)
                )
            },
        containerColor = Color(0xFF2D1B69),
        contentColor = Color.White,
    ) {
        NavigationBarItem(
            selected = currentRoute == "alarm",
            onClick = {
                navController.navigate("alarm")
                onRouteChange("alarm")
            },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_outline_alarm_24),
                    contentDescription = null
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                unselectedIconColor = Color.White.copy(alpha = 0.5f),
                indicatorColor = Color(0xFF1976D2)
            )
        )
        NavigationBarItem(
            selected = currentRoute == "minuteur",
            onClick = {
                navController.navigate("minuteur")
                onRouteChange("minuteur")
            },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_baseline_hourglass_bottom_24),
                    contentDescription = null
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                unselectedIconColor = Color.White.copy(alpha = 0.5f),
                indicatorColor = Color(0xFF1976D2)
            )
        )
        NavigationBarItem(
            selected = currentRoute == "horloge",
            onClick = {
                navController.navigate("horloge")
                onRouteChange("horloge")
            },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_outline_alarm_access_time_24),
                    contentDescription = null
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                unselectedIconColor = Color.White.copy(alpha = 0.5f),
                indicatorColor = Color(0xFF1976D2)
            )
        )
        NavigationBarItem(
            selected = currentRoute == "chrono",
            onClick = {
                navController.navigate("chrono")
                onRouteChange("chrono")
            },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.ic_outline_timer_24),
                    contentDescription = null
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Color.White,
                unselectedIconColor = Color.White.copy(alpha = 0.5f),
                indicatorColor = Color(0xFF1976D2)
            )
        )
    }
}