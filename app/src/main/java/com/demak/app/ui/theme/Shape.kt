package com.demak.app.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val DeMaKShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    // 28.dp (not a 50% pill) — Material3 dialogs use extraLarge for their
    // container, and a 50% radius turns dialogs into ovals.
    extraLarge = RoundedCornerShape(28.dp),
)
