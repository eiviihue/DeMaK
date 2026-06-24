package com.demak.app.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.demak.app.data.model.CalibrationData
import com.demak.app.data.model.UserSettings
import com.demak.app.domain.contract.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : SettingsRepository {

    private object Keys {
        val CURSOR_SPEED = floatPreferencesKey("cursor_speed")
        val CURSOR_SENSITIVITY = floatPreferencesKey("cursor_sensitivity")
        val CURSOR_SIZE = floatPreferencesKey("cursor_size")
        val BLINK_DURATION = longPreferencesKey("blink_duration_ms")
        val LANGUAGE = stringPreferencesKey("language")
        val IS_FIRST_RUN = booleanPreferencesKey("is_first_run")
        val TUTORIAL_COMPLETED = booleanPreferencesKey("tutorial_completed")

        val CAL_CENTER_X = floatPreferencesKey("cal_center_x")
        val CAL_CENTER_Y = floatPreferencesKey("cal_center_y")
        val CAL_OFFSET_X = floatPreferencesKey("cal_offset_x")
        val CAL_OFFSET_Y = floatPreferencesKey("cal_offset_y")
        val CAL_IS_CALIBRATED = booleanPreferencesKey("cal_is_calibrated")
        val CAL_AT = longPreferencesKey("cal_at")
    }

    override val settings: Flow<UserSettings> = dataStore.data.map { p ->
        val defaults = UserSettings()
        UserSettings(
            cursorSpeed = p[Keys.CURSOR_SPEED] ?: defaults.cursorSpeed,
            cursorSensitivity = p[Keys.CURSOR_SENSITIVITY] ?: defaults.cursorSensitivity,
            cursorSize = p[Keys.CURSOR_SIZE] ?: defaults.cursorSize,
            blinkDurationMs = p[Keys.BLINK_DURATION] ?: defaults.blinkDurationMs,
            language = p[Keys.LANGUAGE] ?: defaults.language,
            isFirstRun = p[Keys.IS_FIRST_RUN] ?: defaults.isFirstRun,
            isTutorialCompleted = p[Keys.TUTORIAL_COMPLETED] ?: defaults.isTutorialCompleted,
        )
    }

    override val calibration: Flow<CalibrationData> = dataStore.data.map { p ->
        val defaults = CalibrationData()
        CalibrationData(
            centerPupilX = p[Keys.CAL_CENTER_X] ?: defaults.centerPupilX,
            centerPupilY = p[Keys.CAL_CENTER_Y] ?: defaults.centerPupilY,
            maxPupilOffsetX = p[Keys.CAL_OFFSET_X] ?: defaults.maxPupilOffsetX,
            maxPupilOffsetY = p[Keys.CAL_OFFSET_Y] ?: defaults.maxPupilOffsetY,
            isCalibrated = p[Keys.CAL_IS_CALIBRATED] ?: defaults.isCalibrated,
            calibratedAt = p[Keys.CAL_AT] ?: defaults.calibratedAt,
        )
    }

    override fun isFirstRun(): Flow<Boolean> = dataStore.data.map { it[Keys.IS_FIRST_RUN] ?: true }

    override suspend fun updateCursorSpeed(speed: Float) {
        dataStore.edit { it[Keys.CURSOR_SPEED] = speed }
    }

    override suspend fun updateCursorSensitivity(sensitivity: Float) {
        dataStore.edit { it[Keys.CURSOR_SENSITIVITY] = sensitivity }
    }

    override suspend fun updateCursorSize(size: Float) {
        dataStore.edit { it[Keys.CURSOR_SIZE] = size }
    }

    override suspend fun updateBlinkDuration(durationMs: Long) {
        dataStore.edit { it[Keys.BLINK_DURATION] = durationMs }
    }

    override suspend fun updateLanguage(language: String) {
        dataStore.edit { it[Keys.LANGUAGE] = language }
    }

    override suspend fun saveCalibration(data: CalibrationData) {
        dataStore.edit { p ->
            p[Keys.CAL_CENTER_X] = data.centerPupilX
            p[Keys.CAL_CENTER_Y] = data.centerPupilY
            p[Keys.CAL_OFFSET_X] = data.maxPupilOffsetX
            p[Keys.CAL_OFFSET_Y] = data.maxPupilOffsetY
            p[Keys.CAL_IS_CALIBRATED] = data.isCalibrated
            p[Keys.CAL_AT] = data.calibratedAt
        }
    }

    override suspend fun markTutorialCompleted() {
        dataStore.edit {
            it[Keys.TUTORIAL_COMPLETED] = true
            it[Keys.IS_FIRST_RUN] = false
        }
    }
}
