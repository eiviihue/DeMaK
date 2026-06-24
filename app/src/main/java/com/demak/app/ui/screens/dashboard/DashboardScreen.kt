package com.demak.app.ui.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Widgets
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.demak.app.R
import com.demak.app.ui.components.DeMaKBottomNav
import com.demak.app.ui.components.DeMaKCard
import com.demak.app.ui.navigation.DeMaKRoute
import com.demak.app.ui.theme.DeMaKBlack
import com.demak.app.ui.theme.DeMaKBlue
import com.demak.app.ui.theme.DeMaKBlueDark
import com.demak.app.ui.theme.DeMaKRed

private data class DashboardEntry(
    val label: String,
    val icon: ImageVector,
    val tint: Color,
    val route: String,
)

@Composable
fun DashboardScreen(navController: NavController) {
    val entries = listOf(
        DashboardEntry(stringResource(R.string.menu_gesture_list), Icons.AutoMirrored.Filled.List, DeMaKBlueDark, DeMaKRoute.GestureList.route),
        DashboardEntry(stringResource(R.string.menu_calibration), Icons.Filled.Build, DeMaKBlueDark, DeMaKRoute.Calibration.route),
        DashboardEntry(stringResource(R.string.menu_settings), Icons.Filled.Settings, DeMaKBlueDark, DeMaKRoute.Settings.route),
        DashboardEntry(stringResource(R.string.menu_floating_menu), Icons.Filled.Widgets, DeMaKBlueDark, DeMaKRoute.FloatingMenu.route),
        DashboardEntry(stringResource(R.string.menu_emergency_contact), Icons.Filled.Phone, DeMaKRed, DeMaKRoute.EmergencyContact.route),
    )

    Scaffold(
        bottomBar = { MainBottomNav(navController, DeMaKRoute.Dashboard.route) },
        containerColor = DeMaKBlue,
    ) { inner ->
        Column(
            modifier = Modifier.fillMaxSize().padding(inner).padding(20.dp).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            entries.forEach { entry ->
                DeMaKCard(modifier = Modifier.clickable { navController.navigate(entry.route) }) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            entry.icon,
                            contentDescription = null,
                            tint = entry.tint,
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(entry.tint.copy(alpha = 0.12f))
                                .padding(10.dp),
                        )
                        Text(
                            text = entry.label,
                            style = MaterialTheme.typography.titleLarge,
                            color = DeMaKBlack,
                            modifier = Modifier.padding(start = 16.dp),
                        )
                    }
                }
            }
        }
    }
}

/** Shared bottom navigation used by all main screens. */
@Composable
fun MainBottomNav(navController: NavController, currentRoute: String) {
    DeMaKBottomNav(
        currentRoute = currentRoute,
        onNavigate = { route ->
            // Always rebase on Dashboard so every tab returns to a clean stack.
            // (saveState/restoreState caused Home to restore a sibling tab.)
            navController.navigate(route) {
                popUpTo(DeMaKRoute.Dashboard.route) { inclusive = false }
                launchSingleTop = true
            }
        },
        homeLabel = stringResource(R.string.nav_home),
        gestureLabel = stringResource(R.string.menu_gesture_list),
        calibrationLabel = stringResource(R.string.menu_calibration),
        settingsLabel = stringResource(R.string.menu_settings),
        floatingLabel = stringResource(R.string.menu_floating_menu),
    )
}
