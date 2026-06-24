package com.demak.app.domain.contract

import com.demak.app.data.model.CalibrationData
import com.demak.app.data.model.ContactInfo
import com.demak.app.data.model.CustomAppShortcut
import com.demak.app.data.model.EmergencyContact
import com.demak.app.data.model.InstalledAppInfo
import com.demak.app.data.model.UserSettings
import kotlinx.coroutines.flow.Flow

/** User settings + first-run/calibration persistence. */
interface SettingsRepository {
    val settings: Flow<UserSettings>
    val calibration: Flow<CalibrationData>
    fun isFirstRun(): Flow<Boolean>

    suspend fun updateCursorSpeed(speed: Float)
    suspend fun updateCursorSensitivity(sensitivity: Float)
    suspend fun updateCursorSize(size: Float)
    suspend fun updateBlinkDuration(durationMs: Long)
    suspend fun updateLanguage(language: String)
    suspend fun saveCalibration(data: CalibrationData)
    suspend fun markTutorialCompleted()
}

/** Reads device contacts and stores the chosen emergency contact. */
interface ContactRepository {
    fun getAllContacts(): Flow<List<ContactInfo>>
    fun searchContacts(query: String): Flow<List<ContactInfo>>
    suspend fun setEmergencyContact(contact: EmergencyContact)
    fun getEmergencyContact(): Flow<EmergencyContact?>
}

/** Persists the user's custom floating-menu app shortcuts. */
interface FloatingMenuRepository {
    fun getCustomApps(): Flow<List<CustomAppShortcut>>
    fun getInstalledApps(): List<InstalledAppInfo>
    suspend fun addApp(packageName: String, appName: String)
    suspend fun removeApp(packageName: String)
}
