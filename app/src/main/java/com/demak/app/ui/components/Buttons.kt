package com.demak.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.demak.app.ui.theme.DeMaKBlack
import com.demak.app.ui.theme.DeMaKWhite
import com.demak.app.ui.theme.DeMaKYellow
import com.demak.app.ui.theme.DeMaKYellowDark

/** Primary call-to-action: yellow pill button. */
@Composable
fun DeMaKPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(percent = 50),
        colors = ButtonDefaults.buttonColors(
            containerColor = DeMaKYellow,
            contentColor = DeMaKBlack,
            disabledContainerColor = DeMaKYellow.copy(alpha = 0.4f),
            disabledContentColor = DeMaKBlack.copy(alpha = 0.5f),
        ),
    ) {
        Text(text = text, style = androidx.compose.material3.MaterialTheme.typography.labelLarge)
    }
}

/** Secondary action: white outlined pill button. */
@Composable
fun DeMaKSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    OutlinedButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(percent = 50),
        border = BorderStroke(2.dp, DeMaKWhite),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = DeMaKWhite),
    ) {
        Text(text = text, style = androidx.compose.material3.MaterialTheme.typography.labelLarge)
    }
}
