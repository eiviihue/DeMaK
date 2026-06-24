package com.demak.app.ui.navigation

/** All navigation destinations in the DeMaK app. */
sealed class DeMaKRoute(val route: String) {
    data object Landing : DeMaKRoute("landing")
    data object Prerequisites : DeMaKRoute("prerequisites")

    // Tutorial flow (first-run = full; re-access starts at Overview)
    data object TutorialIntro : DeMaKRoute("tutorial_intro")        // Langkah 1
    data object TutorialPractice : DeMaKRoute("tutorial_practice")  // Langkah 2
    data object TutorialOverview : DeMaKRoute("tutorial_overview")  // 9-gesture list
    data object TutorialDetail : DeMaKRoute("tutorial_detail/{step}") {
        fun create(step: Int) = "tutorial_detail/$step"
        const val ARG_STEP = "step"
    }
    data object TutorialKeyboard : DeMaKRoute("tutorial_keyboard")
    data object TutorialVoice : DeMaKRoute("tutorial_voice")
    data object TutorialDone : DeMaKRoute("tutorial_done")

    // Main app
    data object Dashboard : DeMaKRoute("dashboard")
    data object GestureList : DeMaKRoute("gesture_list")
    data object Calibration : DeMaKRoute("calibration")
    /** First-run calibration step; on completion it continues into the tutorial. */
    data object CalibrationOnboarding : DeMaKRoute("calibration_onboarding")
    data object Settings : DeMaKRoute("settings")
    data object FloatingMenu : DeMaKRoute("floating_menu")
    data object EmergencyContact : DeMaKRoute("emergency_contact")
}
