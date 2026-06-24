package com.demak.app.ui.screens.floating_menu

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.demak.app.R
import com.demak.app.data.model.CustomAppShortcut
import com.demak.app.data.model.InstalledAppInfo
import com.demak.app.ui.components.AppPickerItem

@Composable
fun AppPickerDialog(
    installedApps: List<InstalledAppInfo>,
    addedPackages: Set<String>,
    onToggle: (InstalledAppInfo) -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.done)) } },
        title = { Text(stringResource(R.string.add_app)) },
        text = {
            LazyColumn(modifier = androidx.compose.ui.Modifier.fillMaxWidth().heightIn(max = 420.dp)) {
                items(installedApps, key = { it.packageName }) { app ->
                    AppPickerItem(
                        appName = app.appName,
                        added = app.packageName in addedPackages,
                        onToggle = { onToggle(app) },
                    )
                }
            }
        },
    )
}

// Keeps CustomAppShortcut import meaningful for callers mapping added packages.
internal fun List<CustomAppShortcut>.packageSet(): Set<String> = map { it.packageName }.toSet()
