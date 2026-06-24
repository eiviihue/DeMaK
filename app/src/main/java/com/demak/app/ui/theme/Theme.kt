package com.demak.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DeMaKLightColors = lightColorScheme(
    primary = DeMaKYellow,
    onPrimary = DeMaKBlack,
    secondary = DeMaKBlueDark,
    onSecondary = DeMaKWhite,
    background = DeMaKBlue,
    onBackground = DeMaKWhite,
    surface = DeMaKWhite,
    onSurface = DeMaKBlack,
    error = DeMaKRed,
    onError = DeMaKWhite,
)

/**
 * App-wide Material3 theme. The DeMaK design is a fixed light/blue style, so it
 * intentionally ignores the system dark-mode setting (which otherwise rendered
 * cards and dialogs as dark surfaces).
 */
@Composable
fun DeMaKTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = DeMaKLightColors,
        typography = DeMaKTypography,
        shapes = DeMaKShapes,
        content = content,
    )
}
