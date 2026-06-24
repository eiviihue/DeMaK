package com.demak.app.ui.screens.prerequisites

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModel
import com.demak.app.domain.contract.SettingsRepository
import com.demak.app.service.accessibility.DeMaKAccessibilityService
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import javax.inject.Inject

data class PrerequisitesState(
    val overlayGranted: Boolean = false,
    val cameraGranted: Boolean = false,
    val accessibilityGranted: Boolean = false,
) {
    val allGranted: Boolean get() = overlayGranted && cameraGranted && accessibilityGranted
}

@HiltViewModel
class PrerequisitesViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val settingsRepository: SettingsRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(PrerequisitesState())
    val state: StateFlow<PrerequisitesState> = _state.asStateFlow()

    /** Re-reads the current permission states. Call from ON_RESUME. */
    fun refresh() {
        _state.value = PrerequisitesState(
            overlayGranted = Settings.canDrawOverlays(context),
            cameraGranted = ContextCompat.checkSelfPermission(
                context, android.Manifest.permission.CAMERA,
            ) == android.content.pm.PackageManager.PERMISSION_GRANTED,
            accessibilityGranted = isAccessibilityEnabled(),
        )
    }

    suspend fun isFirstRun(): Boolean = settingsRepository.isFirstRun().first()

    fun overlayIntent(): Intent = Intent(
        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
        Uri.parse("package:${context.packageName}"),
    )

    fun accessibilityIntent(): Intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)

    private fun isAccessibilityEnabled(): Boolean {
        val expected = "${context.packageName}/${DeMaKAccessibilityService::class.java.name}"
        val enabled = Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES,
        ) ?: return false
        return enabled.split(':').any { it.equals(expected, ignoreCase = true) }
    }
}
