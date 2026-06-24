package com.demak.app

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.demak.app.service.TrackingController
import com.demak.app.ui.RootViewModel
import com.demak.app.ui.navigation.DeMaKNavGraph
import com.demak.app.ui.theme.DeMaKBlue
import com.demak.app.ui.theme.DeMaKTheme
import com.demak.app.ui.theme.DeMaKWhite
import dagger.hilt.android.AndroidEntryPoint

/**
 * Single-activity Compose host. Extends AppCompatActivity so the AndroidX
 * per-app locale API (LocaleManager) applies and persists language changes.
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent { DeMaKApp() }
    }

    override fun onResume() {
        super.onResume()
        // Start the camera + cursor foreground service from the foreground (the
        // only place Android 12+ allows starting a camera FGS). No-op until the
        // overlay + camera permissions are granted.
        TrackingController.start(this)
    }
}

@Composable
private fun DeMaKApp(rootViewModel: RootViewModel = hiltViewModel()) {
    DeMaKTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            val start by rootViewModel.startDestination.collectAsState()
            val destination = start
            if (destination == null) {
                Box(
                    modifier = Modifier.fillMaxSize().background(DeMaKBlue),
                    contentAlignment = Alignment.Center,
                ) { CircularProgressIndicator(color = DeMaKWhite) }
            } else {
                val navController = rememberNavController()
                DeMaKNavGraph(navController = navController, startDestination = destination)
            }
        }
    }
}
