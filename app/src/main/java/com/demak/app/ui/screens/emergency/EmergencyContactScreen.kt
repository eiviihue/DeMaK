package com.demak.app.ui.screens.emergency

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.demak.app.R
import com.demak.app.ui.components.ContactListItem
import com.demak.app.ui.components.DeMaKCard
import com.demak.app.ui.components.DeMaKPrimaryButton
import com.demak.app.ui.navigation.DeMaKRoute
import com.demak.app.ui.screens.dashboard.MainBottomNav
import com.demak.app.ui.theme.DeMaKBlack
import com.demak.app.ui.theme.DeMaKBlue
import com.demak.app.ui.theme.DeMaKGrayText
import com.demak.app.ui.theme.DeMaKWhite

@Composable
fun EmergencyContactScreen(
    navController: NavController,
    viewModel: EmergencyContactViewModel = hiltViewModel(),
) {
    val context = LocalContext.current
    val query by viewModel.query.collectAsState()
    val contacts by viewModel.contacts.collectAsState()
    val selected by viewModel.selected.collectAsState()
    val saved by viewModel.savedContact.collectAsState()

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { viewModel.onPermissionResult(it) }

    LaunchedEffect(Unit) {
        val granted = ContextCompat.checkSelfPermission(
            context, Manifest.permission.READ_CONTACTS,
        ) == PackageManager.PERMISSION_GRANTED
        viewModel.onPermissionResult(granted)
        if (!granted) permissionLauncher.launch(Manifest.permission.READ_CONTACTS)
    }

    Scaffold(
        bottomBar = { MainBottomNav(navController, DeMaKRoute.Dashboard.route) },
        containerColor = DeMaKBlue,
    ) { inner ->
        Column(modifier = Modifier.fillMaxSize().padding(inner).padding(20.dp)) {
            Text(
                text = stringResource(R.string.emergency_contact_title),
                style = MaterialTheme.typography.headlineLarge,
                color = DeMaKWhite,
            )
            Text(
                text = stringResource(R.string.emergency_contact_subtitle),
                style = MaterialTheme.typography.bodyMedium,
                color = DeMaKWhite.copy(alpha = 0.9f),
                modifier = Modifier.padding(bottom = 12.dp),
            )

            saved?.let {
                DeMaKCard(modifier = Modifier.padding(bottom = 12.dp)) {
                    Text("${it.name}  •  ${it.phoneNumber}", style = MaterialTheme.typography.bodyLarge, color = DeMaKBlack)
                }
            }

            OutlinedTextField(
                value = query,
                onValueChange = viewModel::setQuery,
                label = { Text(stringResource(R.string.search)) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            )

            DeMaKCard(modifier = Modifier.weight(1f), contentPadding = 4) {
                if (contacts.isEmpty()) {
                    Text(
                        text = stringResource(R.string.search),
                        color = DeMaKGrayText,
                        modifier = Modifier.padding(16.dp),
                    )
                } else {
                    LazyColumn {
                        items(contacts, key = { it.id }) { c ->
                            ContactListItem(
                                name = c.name,
                                phoneNumber = c.phoneNumber,
                                selected = selected?.id == c.id,
                                onClick = { viewModel.select(c) },
                            )
                        }
                    }
                }
            }

            DeMaKPrimaryButton(
                text = stringResource(R.string.save),
                enabled = selected != null,
                onClick = {
                    viewModel.save()
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            )
        }
    }
}
