package com.demak.app.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.demak.app.ui.theme.DeMaKBlack
import com.demak.app.ui.theme.DeMaKRed
import com.demak.app.ui.theme.DeMaKShapes
import com.demak.app.ui.theme.DeMaKWhite

/**
 * Square floating-menu grid item: icon + label centered in the card, with an
 * optional remove badge. Pass [iconBitmap] for a real app icon, else [icon].
 */
@Composable
fun FloatingMenuItem(
    label: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconBitmap: ImageBitmap? = null,
    removable: Boolean = false,
    onRemove: (() -> Unit)? = null,
) {
    Box(modifier = modifier) {
        Card(
            modifier = Modifier.fillMaxWidth().aspectRatio(1.4f).clickable(onClick = onClick),
            shape = DeMaKShapes.medium,
            colors = CardDefaults.cardColors(containerColor = DeMaKWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                if (iconBitmap != null) {
                    Image(bitmap = iconBitmap, contentDescription = label, modifier = Modifier.size(36.dp))
                } else {
                    Icon(icon, contentDescription = label, tint = DeMaKBlack, modifier = Modifier.size(32.dp))
                }
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyMedium,
                    color = DeMaKBlack,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 8.dp),
                )
            }
        }
        if (removable && onRemove != null) {
            Icon(
                Icons.Filled.Close,
                contentDescription = "remove $label",
                tint = DeMaKRed,
                modifier = Modifier.align(Alignment.TopEnd).padding(4.dp).size(20.dp).clickable(onClick = onRemove),
            )
        }
    }
}
