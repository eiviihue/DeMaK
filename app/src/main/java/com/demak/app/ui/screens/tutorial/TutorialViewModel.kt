package com.demak.app.ui.screens.tutorial

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demak.app.domain.contract.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TutorialViewModel @Inject constructor(
    private val repository: SettingsRepository,
) : ViewModel() {
    /** Marks the tutorial complete and clears the first-run flag. */
    fun completeTutorial() = viewModelScope.launch { repository.markTutorialCompleted() }
}
