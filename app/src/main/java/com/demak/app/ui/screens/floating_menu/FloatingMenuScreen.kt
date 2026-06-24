package com.demak.app.ui.screens.floating_menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.drawable.toBitmap
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.VolumeDown
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.demak.app.R
import com.demak.app.ui.components.FloatingMenuItem
import com.demak.app.ui.navigation.DeMaKRoute
import com.demak.app.ui.screens.dashboard.MainBottomNav
import com.demak.app.ui.theme.DeMaKBlue
import com.demak.app.ui.theme.DeMaKBlueDark
import com.demak.app.ui.theme.DeMaKWhite

private data class BuiltInAction(val label: String, val icon: ImageVector)

/** Loads a package's launcher icon as an ImageBitmap (cached per package). */
@Composable
private fun rememberAppIcon(packageName: String): androidx.compose.ui.graphics.ImageBitmap? {
    val context = androidx.compose.ui.platform.LocalContext.current
    return androidx.compose.runtime.remember(packageName) {
        runCatching {
            val drawable = context.packageManager.getApplicationIcon(packageName)
            drawable.toBitmap(96, 96).asImageBitmap()
        }.getOrNull()
    }
}

@Composable
fun FloatingMenuScreen(
    navController: NavController,
    viewModel: FloatingMenuViewModel = hiltViewModel(),
) {
    val customApps by viewModel.customApps.collectAsState()
    val installedApps by viewModel.installedApps.collectAsState()
    val removeMode by viewModel.removeMode.collectAsState()
    val showPicker by viewModel.showPicker.collectAsState()

    val builtIns = listOf(
        BuiltInAction(stringResource(R.string.volume_up), Icons.Filled.VolumeUp),
        BuiltInAction(stringResource(R.string.notification), Icons.Filled.Notifications),
        BuiltInAction(stringResource(R.string.volume_down), Icons.Filled.VolumeDown),
        BuiltInAction(stringResource(R.string.sos), Icons.Filled.Warning),
        BuiltInAction(stringResource(R.string.pause), Icons.Filled.Pause),
        BuiltInAction(stringResource(R.string.lock_screen), Icons.Filled.Lock),
    )

    Scaffold(
        bottomBar = { MainBottomNav(navController, DeMaKRoute.FloatingMenu.route) },
        containerColor = DeMaKBlue,
        floatingActionButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FloatingActionButton(onClick = viewModel::toggleRemoveMode, containerColor = DeMaKWhite) {
                    Icon(Icons.Filled.Remove, contentDescription = "remove mode", tint = DeMaKBlueDark)
                }
                FloatingActionButton(onClick = viewModel::openPicker, containerColor = DeMaKWhite) {
                    Icon(Icons.Filled.Add, contentDescription = stringResource(R.string.add_app), tint = DeMaKBlueDark)
                }
            }
        },
    ) { inner ->
        Column(modifier = Modifier.fillMaxSize().padding(inner).padding(20.dp)) {
            Text(
                text = stringResource(R.string.menu_floating_menu),
                style = MaterialTheme.typography.headlineLarge,
                color = DeMaKWhite,
                modifier = Modifier.padding(bottom = 12.dp),
            )
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                items(builtIns) { action ->
                    FloatingMenuItem(label = action.label, icon = action.icon, onClick = {})
                }
                items(customApps, key = { it.packageName }) { app ->
                    FloatingMenuItem(
                        label = app.appName,
                        icon = Icons.Filled.Apps,
                        iconBitmap = rememberAppIcon(app.packageName),
                        onClick = {},
                        removable = removeMode,
                        onRemove = { viewModel.removeApp(app.packageName) },
                    )
                }
            }
        }
    }

    if (showPicker) {
        AppPickerDialog(
            installedApps = installedApps,
            addedPackages = customApps.packageSet(),
            onToggle = { app ->
                if (customApps.any { it.packageName == app.packageName }) {
                    viewModel.removeApp(app.packageName)
                } else {
                    viewModel.addApp(app)
                }
            },
            onDismiss = viewModel::closePicker,
        )
    }
}
