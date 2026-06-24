package com.demak.app.data.model

import androidx.annotation.StringRes

/** Icon style shown on a tutorial detail page. */
enum class TutorialIconType {
    EYE_CLOSED_RIGHT, EYE_CLOSED_LEFT, ARROW_RIGHT, ARROW_LEFT,
    CURSOR_CLICK, ZOOM_IN, ZOOM_OUT, KEYBOARD, MICROPHONE,
}

/** Content of a single tutorial detail page. */
data class TutorialStep(
    val stepNumber: Int,
    val totalSteps: Int,
    @StringRes val titleRes: Int,
    @StringRes val subtitleRes: Int,
    val iconType: TutorialIconType,
    @StringRes val howToSteps: List<Int> = emptyList(),
    @StringRes val tips: List<Int> = emptyList(),
    val gestureType: GestureType = GestureType.NONE,
)
