package com.demak.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.demak.app.ui.screens.calibration.CalibrationScreen
import com.demak.app.ui.screens.dashboard.DashboardScreen
import com.demak.app.ui.screens.emergency.EmergencyContactScreen
import com.demak.app.ui.screens.floating_menu.FloatingMenuScreen
import com.demak.app.ui.screens.gestures.GestureListScreen
import com.demak.app.ui.screens.landing.LandingScreen
import com.demak.app.ui.screens.prerequisites.PrerequisitesScreen
import com.demak.app.ui.screens.settings.SettingsScreen
import com.demak.app.ui.screens.tutorial.TutorialDetailScreen
import com.demak.app.ui.screens.tutorial.TutorialDoneScreen
import com.demak.app.ui.screens.tutorial.TutorialIntroScreen
import com.demak.app.ui.screens.tutorial.TutorialKeyboardScreen
import com.demak.app.ui.screens.tutorial.TutorialOverviewScreen
import com.demak.app.ui.screens.tutorial.TutorialPracticeScreen
import com.demak.app.ui.screens.tutorial.TutorialVoiceScreen

/**
 * Central navigation graph. Destinations are wired here once; feature screens
 * are swapped in by replacing their composable implementation, never this file.
 */
@Composable
fun DeMaKNavGraph(
    navController: NavHostController,
    startDestination: String = DeMaKRoute.Landing.route,
) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(DeMaKRoute.Landing.route) { LandingScreen(navController) }
        composable(DeMaKRoute.Prerequisites.route) { PrerequisitesScreen(navController) }

        composable(DeMaKRoute.TutorialIntro.route) { TutorialIntroScreen(navController) }
        composable(DeMaKRoute.TutorialPractice.route) { TutorialPracticeScreen(navController) }
        composable(DeMaKRoute.TutorialOverview.route) { TutorialOverviewScreen(navController) }
        composable(
            route = DeMaKRoute.TutorialDetail.route,
            arguments = listOf(navArgument(DeMaKRoute.TutorialDetail.ARG_STEP) {
                type = NavType.IntType
            }),
        ) { entry ->
            val step = entry.arguments?.getInt(DeMaKRoute.TutorialDetail.ARG_STEP) ?: 1
            TutorialDetailScreen(navController, step)
        }
        composable(DeMaKRoute.TutorialKeyboard.route) { TutorialKeyboardScreen(navController) }
        composable(DeMaKRoute.TutorialVoice.route) { TutorialVoiceScreen(navController) }
        composable(DeMaKRoute.TutorialDone.route) { TutorialDoneScreen(navController) }

        composable(DeMaKRoute.Dashboard.route) { DashboardScreen(navController) }
        composable(DeMaKRoute.GestureList.route) { GestureListScreen(navController) }
        composable(DeMaKRoute.Calibration.route) { CalibrationScreen(navController, onboarding = false) }
        composable(DeMaKRoute.CalibrationOnboarding.route) { CalibrationScreen(navController, onboarding = true) }
        composable(DeMaKRoute.Settings.route) { SettingsScreen(navController) }
        composable(DeMaKRoute.FloatingMenu.route) { FloatingMenuScreen(navController) }
        composable(DeMaKRoute.EmergencyContact.route) { EmergencyContactScreen(navController) }
    }
}
