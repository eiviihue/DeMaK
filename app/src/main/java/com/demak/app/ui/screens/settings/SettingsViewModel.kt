package com.demak.app.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demak.app.data.model.UserSettings
import com.demak.app.domain.contract.SettingsRepository
import com.demak.app.service.locale.LocaleManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repository: SettingsRepository,
    private val localeManager: LocaleManager,
) : ViewModel() {

    val settings: StateFlow<UserSettings> = repository.settings.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = UserSettings(),
    )

    fun setCursorSpeed(value: Float) = viewModelScope.launch { repository.updateCursorSpeed(value) }
    fun setCursorSensitivity(value: Float) = viewModelScope.launch { repository.updateCursorSensitivity(value) }
    fun setCursorSize(value: Float) = viewModelScope.launch { repository.updateCursorSize(value) }
    fun setLanguage(lang: String) = viewModelScope.launch {
        repository.updateLanguage(lang)
        localeManager.setLanguage(lang)
    }

    fun changeBlinkDuration(deltaMs: Long) = viewModelScope.launch {
        val current = settings.value.blinkDurationMs
        val next = (current + deltaMs).coerceIn(MIN_BLINK_MS, MAX_BLINK_MS)
        repository.updateBlinkDuration(next)
    }

    companion object {
        const val MIN_BLINK_MS = 500L
        const val MAX_BLINK_MS = 3000L
        const val BLINK_STEP_MS = 500L
    }
}
