package com.demak.app.domain.contract

/** Intent actions used to control DeMaK's background services. */
object DeMaKServiceActions {
    const val ACTION_START_TRACKING = "com.demak.START_TRACKING"
    const val ACTION_STOP_TRACKING = "com.demak.STOP_TRACKING"
    const val ACTION_PAUSE_TRACKING = "com.demak.PAUSE_TRACKING"
    const val ACTION_RESUME_TRACKING = "com.demak.RESUME_TRACKING"
    const val ACTION_SHOW_FLOATING_MENU = "com.demak.SHOW_FLOATING_MENU"
    const val ACTION_HIDE_FLOATING_MENU = "com.demak.HIDE_FLOATING_MENU"
}
