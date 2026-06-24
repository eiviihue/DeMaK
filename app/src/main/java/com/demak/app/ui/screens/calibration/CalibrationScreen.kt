package com.demak.app.ui.screens.calibration

import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.demak.app.R
import com.demak.app.domain.contract.CalibrationState
import com.demak.app.ui.components.DeMaKPrimaryButton
import com.demak.app.ui.components.DeMaKSecondaryButton
import com.demak.app.ui.navigation.DeMaKRoute
import com.demak.app.ui.screens.dashboard.MainBottomNav
import com.demak.app.ui.theme.DeMaKBlue
import com.demak.app.ui.theme.DeMaKGreen
import com.demak.app.ui.theme.DeMaKRed
import com.demak.app.ui.theme.DeMaKShapes
import com.demak.app.ui.theme.DeMaKWhite

@Composable
fun CalibrationScreen(
    navController: NavController,
    onboarding: Boolean = false,
    viewModel: CalibrationViewModel = hiltViewModel(),
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val state by viewModel.state.collectAsState()
    val capture by viewModel.capture.collectAsState()
    val previewView = remember { PreviewView(context) }

    DisposableEffect(Unit) {
        viewModel.onEnter(lifecycleOwner, previewView)
        onDispose { viewModel.onExit() }
    }

    val instruction = when (state) {
        CalibrationState.STEP_VERTICAL -> stringResource(R.string.calibration_vertical)
        CalibrationState.STEP_HORIZONTAL -> stringResource(R.string.calibration_horizontal)
        CalibrationState.COMPLETED -> stringResource(R.string.done)
        else -> stringResource(R.string.calibration_center)
    }
    val captureStep = when (state) {
        CalibrationState.STEP_CENTER, CalibrationState.IDLE -> 1
        CalibrationState.STEP_VERTICAL -> 2
        else -> 3
    }

    Scaffold(
        bottomBar = { if (!onboarding) MainBottomNav(navController, DeMaKRoute.Calibration.route) },
        containerColor = DeMaKBlue,
    ) { inner ->
        Column(
            modifier = Modifier.fillMaxSize().padding(inner).padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                text = stringResource(R.string.calibration_title),
                style = MaterialTheme.typography.headlineMedium,
                color = DeMaKWhite,
            )
            if (state != CalibrationState.COMPLETED) {
                Text(
                    text = stringResource(R.string.calibration_step_format, captureStep),
                    style = MaterialTheme.typography.bodyMedium,
                    color = DeMaKWhite.copy(alpha = 0.85f),
                    fontWeight = FontWeight.Bold,
                )
            }
            Text(
                text = instruction,
                style = MaterialTheme.typography.bodyLarge,
                color = DeMaKWhite.copy(alpha = 0.9f),
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.75f)
                    .clip(DeMaKShapes.large)
                    .background(DeMaKWhite.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center,
            ) {
                AndroidView(factory = { previewView }, modifier = Modifier.fillMaxSize())

                // Feedback overlay on top of the camera preview.
                when (capture) {
                    CaptureState.CAPTURING -> FeedbackBadge(scrim = true) {
                        CircularProgressIndicator(color = DeMaKWhite, strokeWidth = 5.dp, modifier = Modifier.size(64.dp))
                    }
                    CaptureState.SUCCESS -> FeedbackBadge(scrim = true) {
                        BadgeCircle(DeMaKGreen) { Icon(Icons.Filled.Check, null, tint = DeMaKWhite, modifier = Modifier.size(48.dp)) }
                    }
                    CaptureState.ERROR -> FeedbackBadge(scrim = true) {
                        BadgeCircle(DeMaKRed) { Icon(Icons.Filled.Close, null, tint = DeMaKWhite, modifier = Modifier.size(48.dp)) }
                    }
                    CaptureState.IDLE -> Unit
                }
            }

            // Status line under the preview.
            val status = when (capture) {
                CaptureState.CAPTURING -> stringResource(R.string.calibration_capturing)
                CaptureState.SUCCESS -> stringResource(R.string.calibration_success)
                CaptureState.ERROR -> stringResource(R.string.calibration_error)
                CaptureState.IDLE -> ""
            }
            if (status.isNotEmpty()) {
                Text(status, color = DeMaKWhite, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyLarge)
            }

            when {
                state == CalibrationState.COMPLETED -> DeMaKPrimaryButton(
                    text = if (onboarding) stringResource(R.string.next) else stringResource(R.string.done),
                    onClick = {
                        if (onboarding) {
                            navController.navigate(DeMaKRoute.TutorialIntro.route) {
                                popUpTo(DeMaKRoute.CalibrationOnboarding.route) { inclusive = true }
                            }
                        } else {
                            navController.popBackStack()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                )
                capture == CaptureState.ERROR -> DeMaKSecondaryButton(
                    text = stringResource(R.string.calibration_retry),
                    onClick = { viewModel.dismissError() },
                    modifier = Modifier.fillMaxWidth(),
                )
                else -> DeMaKPrimaryButton(
                    text = stringResource(R.string.calibration_capture),
                    onClick = { viewModel.captureStep(captureStep) },
                    enabled = capture == CaptureState.IDLE,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        }
    }
}

@Composable
private fun FeedbackBadge(scrim: Boolean, content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(if (scrim) DeMaKBlue.copy(alpha = 0.35f) else DeMaKWhite.copy(alpha = 0f)),
        contentAlignment = Alignment.Center,
    ) { content() }
}

@Composable
private fun BadgeCircle(color: androidx.compose.ui.graphics.Color, content: @Composable () -> Unit) {
    Box(
        modifier = Modifier.size(84.dp).clip(CircleShape).background(color),
        contentAlignment = Alignment.Center,
    ) { content() }
}
