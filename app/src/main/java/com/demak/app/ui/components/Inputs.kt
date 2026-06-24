package com.demak.app.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.demak.app.ui.theme.DeMaKBlack
import com.demak.app.ui.theme.DeMaKBlueDark
import com.demak.app.ui.theme.DeMaKYellow

/** Slider with a numeric range, used for cursor speed/sensitivity/size. */
@Composable
fun DeMaKSlider(
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    modifier: Modifier = Modifier,
    steps: Int = 0,
) {
    Slider(
        value = value,
        onValueChange = onValueChange,
        valueRange = valueRange,
        steps = steps,
        modifier = modifier.fillMaxWidth(),
        colors = SliderDefaults.colors(
            thumbColor = DeMaKBlueDark,
            activeTrackColor = DeMaKBlueDark,
        ),
    )
}

/** A "− value +" stepper, used for blink duration. */
@Composable
fun DeMaKStepper(
    valueLabel: String,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit,
    modifier: Modifier = Modifier,
    decrementEnabled: Boolean = true,
    incrementEnabled: Boolean = true,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        FilledIconButton(
            onClick = onDecrement,
            enabled = decrementEnabled,
            modifier = Modifier.size(48.dp),
            colors = IconButtonDefaults.filledIconButtonColors(containerColor = DeMaKYellow, contentColor = DeMaKBlack),
        ) { Icon(Icons.Filled.Remove, contentDescription = "decrement") }

        Text(text = valueLabel, style = MaterialTheme.typography.titleLarge, color = DeMaKBlack)

        FilledIconButton(
            onClick = onIncrement,
            enabled = incrementEnabled,
            modifier = Modifier.size(48.dp),
            colors = IconButtonDefaults.filledIconButtonColors(containerColor = DeMaKYellow, contentColor = DeMaKBlack),
        ) { Icon(Icons.Filled.Add, contentDescription = "increment") }
    }
}
