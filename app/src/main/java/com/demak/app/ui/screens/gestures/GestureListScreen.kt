package com.demak.app.ui.screens.gestures

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.RemoveRedEye
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.demak.app.R
import com.demak.app.ui.components.DeMaKCard
import com.demak.app.ui.components.DeMaKPrimaryButton
import com.demak.app.ui.components.GestureListItem
import com.demak.app.ui.navigation.DeMaKRoute
import com.demak.app.ui.screens.dashboard.MainBottomNav
import com.demak.app.ui.theme.DeMaKBlue
import com.demak.app.ui.theme.DeMaKBluePale
import com.demak.app.ui.theme.DeMaKGreenLight
import com.demak.app.ui.theme.DeMaKPink
import com.demak.app.ui.theme.DeMaKPurple
import com.demak.app.ui.theme.DeMaKTeal
import com.demak.app.ui.theme.DeMaKWhite

@Composable
fun GestureListScreen(navController: NavController) {
    Scaffold(
        bottomBar = { MainBottomNav(navController, DeMaKRoute.GestureList.route) },
        containerColor = DeMaKBlue,
    ) { inner ->
        Column(
            modifier = Modifier.fillMaxSize().padding(inner).padding(20.dp).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = stringResource(R.string.menu_gesture_list),
                style = MaterialTheme.typography.headlineLarge,
                color = DeMaKWhite,
            )
            DeMaKCard(contentPadding = 8) {
                GestureListItem(stringResource(R.string.gesture_scroll_up), stringResource(R.string.gesture_scroll_up_desc), DeMaKPink, Icons.Filled.RemoveRedEye, {})
                GestureListItem(stringResource(R.string.gesture_scroll_down), stringResource(R.string.gesture_scroll_down_desc), DeMaKGreenLight, Icons.Filled.RemoveRedEye, {})
                GestureListItem(stringResource(R.string.gesture_next), stringResource(R.string.gesture_next_desc), DeMaKBluePale, Icons.AutoMirrored.Filled.ArrowForward, {})
                GestureListItem(stringResource(R.string.gesture_prev), stringResource(R.string.gesture_prev_desc), DeMaKPink, Icons.AutoMirrored.Filled.ArrowBack, {})
                GestureListItem(stringResource(R.string.gesture_confirm), stringResource(R.string.gesture_confirm_desc), DeMaKPurple, Icons.Filled.TouchApp, {})
                GestureListItem(stringResource(R.string.gesture_zoom_in), stringResource(R.string.gesture_zoom_in_desc), DeMaKPink, Icons.Filled.ZoomIn, {})
                GestureListItem(stringResource(R.string.gesture_zoom_out), stringResource(R.string.gesture_zoom_out_desc), DeMaKBluePale, Icons.Filled.ZoomOut, {})
                GestureListItem(stringResource(R.string.gesture_input_text), stringResource(R.string.gesture_input_text_desc), DeMaKTeal, Icons.Filled.TouchApp, {})
                GestureListItem(stringResource(R.string.gesture_voice), stringResource(R.string.gesture_voice_desc), DeMaKPurple, Icons.Filled.TouchApp, {})
            }
            DeMaKPrimaryButton(
                text = stringResource(R.string.start_tutorial),
                onClick = { navController.navigate(DeMaKRoute.TutorialOverview.route) },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
