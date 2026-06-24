package com.demak.app.ui.screens.prerequisites

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.navigation.NavController
import com.demak.app.R
import com.demak.app.ui.components.DeMaKCard
import com.demak.app.ui.components.DeMaKPrimaryButton
import com.demak.app.ui.components.DeMaKSecondaryButton
import com.demak.app.ui.components.PermissionToggleRow
import com.demak.app.ui.navigation.DeMaKRoute
import com.demak.app.ui.theme.DeMaKBlue
import com.demak.app.ui.theme.DeMaKWhite
import kotlinx.coroutines.launch

@Composable
fun PrerequisitesScreen(
    navController: NavController,
    viewModel: PrerequisitesViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    // Re-check permissions whenever the screen resumes (e.g. returning from Settings).
    LifecycleResumeEffect(Unit) {
        viewModel.refresh()
        onPauseOrDispose { }
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { viewModel.refresh() }

    val settingsLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult(),
    ) { viewModel.refresh() }

    Column(
        modifier = Modifier.fillMaxSize().background(DeMaKBlue).padding(24.dp),
        horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally,
    ) {
        androidx.compose.material3.Text(
            text = stringResource(R.string.enable_permissions),
            style = androidx.compose.material3.MaterialTheme.typography.headlineLarge,
            color = DeMaKWhite,
        )
        androidx.compose.material3.Text(
            text = stringResource(R.string.permissions_subtitle),
            style = androidx.compose.material3.MaterialTheme.typography.bodyMedium,
            color = DeMaKWhite.copy(alpha = 0.9f),
            modifier = Modifier.padding(top = 8.dp),
        )

        Spacer(Modifier.height(24.dp))

        DeMaKCard(modifier = Modifier.padding(bottom = 12.dp), contentPadding = 0) {
            PermissionToggleRow(
                label = stringResource(R.string.permission_overlay),
                checked = state.overlayGranted,
                onToggle = { settingsLauncher.launch(viewModel.overlayIntent()) },
            )
        }
        DeMaKCard(modifier = Modifier.padding(bottom = 12.dp), contentPadding = 0) {
            PermissionToggleRow(
                label = stringResource(R.string.permission_camera),
                checked = state.cameraGranted,
                onToggle = { cameraLauncher.launch(android.Manifest.permission.CAMERA) },
            )
        }
        DeMaKCard(modifier = Modifier.padding(bottom = 12.dp), contentPadding = 0) {
            PermissionToggleRow(
                label = stringResource(R.string.permission_accessibility),
                checked = state.accessibilityGranted,
                onToggle = { settingsLauncher.launch(viewModel.accessibilityIntent()) },
            )
        }

        Spacer(Modifier.weight(1f))

        DeMaKPrimaryButton(
            text = stringResource(R.string.next),
            enabled = state.allGranted,
            onClick = {
                scope.launch {
                    // First run calibrates before the tutorial; returning users go home.
                    val dest = if (viewModel.isFirstRun()) {
                        DeMaKRoute.CalibrationOnboarding.route
                    } else {
                        DeMaKRoute.Dashboard.route
                    }
                    navController.navigate(dest) {
                        popUpTo(DeMaKRoute.Landing.route) { inclusive = true }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
        )
        DeMaKSecondaryButton(
            text = stringResource(R.string.previous),
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        )
    }
}
