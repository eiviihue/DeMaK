package com.demak.app.ui.components

import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.demak.app.ui.theme.DeMaKShapes
import com.demak.app.ui.theme.DeMaKWhite

/** White rounded card matching the DeMaK design language. */
@Composable
fun DeMaKCard(
    modifier: Modifier = Modifier,
    contentPadding: Int = 16,
    content: @Composable ColumnScope.() -> Unit,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = DeMaKShapes.medium,
        colors = CardDefaults.cardColors(containerColor = DeMaKWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(modifier = Modifier.padding(contentPadding.dp), content = content)
    }
}
