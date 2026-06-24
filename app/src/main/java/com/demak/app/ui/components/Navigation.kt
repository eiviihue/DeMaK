package com.demak.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.demak.app.ui.navigation.DeMaKRoute
import com.demak.app.ui.theme.DeMaKBlack
import com.demak.app.ui.theme.DeMaKBlueDark
import com.demak.app.ui.theme.DeMaKWhite

/** A bottom-nav tab definition. */
data class DeMaKNavItem(val route: String, val label: String, val icon: ImageVector)

/** Floating pill-style 5-tab bottom navigation. */
@Composable
fun DeMaKBottomNav(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    homeLabel: String,
    gestureLabel: String,
    calibrationLabel: String,
    settingsLabel: String,
    floatingLabel: String,
) {
    val items = listOf(
        DeMaKNavItem(DeMaKRoute.Dashboard.route, homeLabel, Icons.Filled.Home),
        DeMaKNavItem(DeMaKRoute.GestureList.route, gestureLabel, Icons.AutoMirrored.Filled.List),
        DeMaKNavItem(DeMaKRoute.Calibration.route, calibrationLabel, Icons.Filled.Visibility),
        DeMaKNavItem(DeMaKRoute.Settings.route, settingsLabel, Icons.Filled.Settings),
        DeMaKNavItem(DeMaKRoute.FloatingMenu.route, floatingLabel, Icons.Filled.Menu),
    )
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        shape = RoundedCornerShape(32.dp),
        color = DeMaKWhite.copy(alpha = 0.92f),
        shadowElevation = 8.dp,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            items.forEach { item ->
                val selected = currentRoute == item.route
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { if (!selected) onNavigate(item.route) }
                        .padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (selected) DeMaKBlueDark else androidx.compose.ui.graphics.Color.Transparent)
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            item.icon,
                            contentDescription = item.label,
                            tint = if (selected) DeMaKWhite else DeMaKBlack.copy(alpha = 0.55f),
                        )
                    }
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (selected) DeMaKBlueDark else DeMaKBlack.copy(alpha = 0.55f),
                        textAlign = TextAlign.Center,
                        maxLines = 2,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                        modifier = Modifier.padding(top = 2.dp),
                    )
                }
            }
        }
    }
}

/** Top bar for tutorial detail pages: back arrow, "Step X dari Y", skip. */
@Composable
fun DeMaKTopBar(
    stepText: String,
    onBack: () -> Unit,
    onSkip: () -> Unit,
    skipText: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
    ) {
        TextButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "back", tint = DeMaKWhite)
        }
        Text(
            text = stepText,
            color = DeMaKWhite,
            fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.titleLarge,
        )
        TextButton(onClick = onSkip) {
            Text(skipText, color = DeMaKWhite)
        }
    }
}
