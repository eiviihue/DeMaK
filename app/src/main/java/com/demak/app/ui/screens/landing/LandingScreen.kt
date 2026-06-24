package com.demak.app.ui.screens.landing

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.demak.app.R
import com.demak.app.ui.navigation.DeMaKRoute
import com.demak.app.ui.theme.DeMaKBlue
import com.demak.app.ui.theme.DeMaKBlueDark
import com.demak.app.ui.theme.DeMaKWhite

@Composable
fun LandingScreen(navController: NavController) {
    Box(
        modifier = Modifier.fillMaxSize().background(DeMaKBlue),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = stringResource(R.string.welcome),
                style = MaterialTheme.typography.displayLarge,
                color = DeMaKWhite,
                textAlign = TextAlign.Center,
            )
            Box(
                modifier = Modifier.padding(top = 32.dp).size(120.dp).clip(CircleShape)
                    .background(DeMaKWhite.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    Icons.Filled.Visibility,
                    contentDescription = null,
                    tint = DeMaKWhite,
                    modifier = Modifier.size(72.dp),
                )
            }
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineLarge,
                color = DeMaKWhite,
                modifier = Modifier.padding(top = 24.dp),
            )
            Text(
                text = stringResource(R.string.app_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                color = DeMaKWhite.copy(alpha = 0.9f),
            )
            Box(
                modifier = Modifier.padding(top = 48.dp).size(72.dp).clip(CircleShape)
                    .background(DeMaKBlueDark)
                    .clickable { navController.navigate(DeMaKRoute.Prerequisites.route) },
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    Icons.Filled.PlayArrow,
                    contentDescription = stringResource(R.string.next),
                    tint = DeMaKWhite,
                    modifier = Modifier.size(40.dp),
                )
            }
        }
    }
}
