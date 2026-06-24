package com.demak.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demak.app.domain.contract.SettingsRepository
import com.demak.app.ui.navigation.DeMaKRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * Decides the navigation start destination once at launch: first-time users go
 * through onboarding (Landing -> permissions -> calibration -> tutorial), while
 * returning users land straight on the Dashboard.
 */
@HiltViewModel
class RootViewModel @Inject constructor(
    settingsRepository: SettingsRepository,
) : ViewModel() {

    private val _startDestination = MutableStateFlow<String?>(null)
    val startDestination: StateFlow<String?> = _startDestination.asStateFlow()

    init {
        viewModelScope.launch {
            val firstRun = settingsRepository.isFirstRun().first()
            _startDestination.value =
                if (firstRun) DeMaKRoute.Landing.route else DeMaKRoute.Dashboard.route
        }
    }
}
