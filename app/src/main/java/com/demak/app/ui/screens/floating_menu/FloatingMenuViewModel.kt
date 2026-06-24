package com.demak.app.ui.screens.floating_menu

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demak.app.data.model.CustomAppShortcut
import com.demak.app.data.model.InstalledAppInfo
import com.demak.app.domain.contract.FloatingMenuRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class FloatingMenuViewModel @Inject constructor(
    private val repository: FloatingMenuRepository,
) : ViewModel() {

    val customApps: StateFlow<List<CustomAppShortcut>> = repository.getCustomApps()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _installedApps = MutableStateFlow<List<InstalledAppInfo>>(emptyList())
    val installedApps: StateFlow<List<InstalledAppInfo>> = _installedApps.asStateFlow()

    private val _removeMode = MutableStateFlow(false)
    val removeMode: StateFlow<Boolean> = _removeMode.asStateFlow()

    private val _showPicker = MutableStateFlow(false)
    val showPicker: StateFlow<Boolean> = _showPicker.asStateFlow()

    fun toggleRemoveMode() { _removeMode.value = !_removeMode.value }

    fun openPicker() {
        _showPicker.value = true
        viewModelScope.launch {
            _installedApps.value = withContext(Dispatchers.IO) { repository.getInstalledApps() }
        }
    }

    fun closePicker() { _showPicker.value = false }

    fun addApp(app: InstalledAppInfo) = viewModelScope.launch {
        repository.addApp(app.packageName, app.appName)
    }

    fun removeApp(packageName: String) = viewModelScope.launch {
        repository.removeApp(packageName)
    }
}
