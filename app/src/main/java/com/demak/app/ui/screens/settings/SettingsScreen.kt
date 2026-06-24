package com.demak.app.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.demak.app.R
import com.demak.app.ui.components.DeMaKCard
import com.demak.app.ui.components.DeMaKSlider
import com.demak.app.ui.components.DeMaKStepper
import com.demak.app.ui.navigation.DeMaKRoute
import com.demak.app.ui.screens.dashboard.MainBottomNav
import com.demak.app.ui.theme.DeMaKBlack
import com.demak.app.ui.theme.DeMaKBlue
import com.demak.app.ui.theme.DeMaKGrayText
import com.demak.app.ui.theme.DeMaKWhite

@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val settings by viewModel.settings.collectAsState()

    Scaffold(
        bottomBar = { MainBottomNav(navController, DeMaKRoute.Settings.route) },
        containerColor = DeMaKBlue,
    ) { inner ->
        Column(
            modifier = Modifier.fillMaxSize().padding(inner).padding(20.dp).verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = stringResource(R.string.menu_settings),
                style = MaterialTheme.typography.headlineLarge,
                color = DeMaKWhite,
            )

            SliderCard(
                title = stringResource(R.string.setting_cursor_speed),
                subtitle = stringResource(R.string.setting_cursor_speed_desc),
                value = settings.cursorSpeed,
                range = 0.5f..3.0f,
                onChange = viewModel::setCursorSpeed,
            )
            SliderCard(
                title = stringResource(R.string.setting_cursor_sensitivity),
                subtitle = stringResource(R.string.setting_cursor_sensitivity_desc),
                value = settings.cursorSensitivity,
                range = 0.5f..3.0f,
                onChange = viewModel::setCursorSensitivity,
            )
            SliderCard(
                title = stringResource(R.string.setting_cursor_size),
                subtitle = stringResource(R.string.setting_cursor_size_desc),
                value = settings.cursorSize,
                range = 0.5f..2.0f,
                onChange = viewModel::setCursorSize,
            )

            DeMaKCard {
                Text(stringResource(R.string.setting_blink_duration), style = MaterialTheme.typography.titleLarge, color = DeMaKBlack)
                Text(stringResource(R.string.setting_blink_duration_desc), style = MaterialTheme.typography.bodyMedium, color = DeMaKGrayText, modifier = Modifier.padding(bottom = 12.dp))
                DeMaKStepper(
                    valueLabel = String.format("%.1f s", settings.blinkDurationMs / 1000f),
                    onDecrement = { viewModel.changeBlinkDuration(-SettingsViewModel.BLINK_STEP_MS) },
                    onIncrement = { viewModel.changeBlinkDuration(SettingsViewModel.BLINK_STEP_MS) },
                    decrementEnabled = settings.blinkDurationMs > SettingsViewModel.MIN_BLINK_MS,
                    incrementEnabled = settings.blinkDurationMs < SettingsViewModel.MAX_BLINK_MS,
                )
            }

            DeMaKCard {
                Text(stringResource(R.string.setting_language), style = MaterialTheme.typography.titleLarge, color = DeMaKBlack, modifier = Modifier.padding(bottom = 12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    FilterChip(
                        selected = settings.language == "id",
                        onClick = { viewModel.setLanguage("id") },
                        label = { Text("Indonesia") },
                    )
                    FilterChip(
                        selected = settings.language == "en",
                        onClick = { viewModel.setLanguage("en") },
                        label = { Text("English") },
                    )
                }
            }

            val context = androidx.compose.ui.platform.LocalContext.current
            DeMaKCard {
                Text(stringResource(R.string.setting_keyboard), style = MaterialTheme.typography.titleLarge, color = DeMaKBlack)
                Text(stringResource(R.string.setting_keyboard_desc), style = MaterialTheme.typography.bodyMedium, color = DeMaKGrayText, modifier = Modifier.padding(top = 4.dp, bottom = 12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    com.demak.app.ui.components.DeMaKPrimaryButton(
                        text = stringResource(R.string.enable_keyboard),
                        onClick = {
                            context.startActivity(
                                android.content.Intent(android.provider.Settings.ACTION_INPUT_METHOD_SETTINGS)
                                    .addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK),
                            )
                        },
                        modifier = Modifier.weight(1f),
                    )
                    com.demak.app.ui.components.DeMaKPrimaryButton(
                        text = stringResource(R.string.select_keyboard),
                        onClick = {
                            val imm = context.getSystemService(android.content.Context.INPUT_METHOD_SERVICE)
                                as android.view.inputmethod.InputMethodManager
                            imm.showInputMethodPicker()
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun SliderCard(
    title: String,
    subtitle: String,
    value: Float,
    range: ClosedFloatingPointRange<Float>,
    onChange: (Float) -> Unit,
) {
    DeMaKCard {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text(title, style = MaterialTheme.typography.titleLarge, color = DeMaKBlack)
            Text(String.format("%.1f", value), style = MaterialTheme.typography.bodyLarge, color = DeMaKGrayText)
        }
        Text(subtitle, style = MaterialTheme.typography.bodyMedium, color = DeMaKGrayText, modifier = Modifier.padding(bottom = 8.dp))
        DeMaKSlider(value = value, onValueChange = onChange, valueRange = range)
    }
}
