package com.demak.app.data.model

/** User-tunable settings, persisted in DataStore. */
data class UserSettings(
    val cursorSpeed: Float = 1.0f,         // 0.5–3.0
    val cursorSensitivity: Float = 1.0f,   // 0.5–3.0
    val cursorSize: Float = 1.0f,          // 0.5–2.0
    val blinkDurationMs: Long = 1500L,     // 500–3000ms (also the scroll hold time)
    val language: String = "id",           // "id" | "en"
    val isFirstRun: Boolean = true,
    val isTutorialCompleted: Boolean = false,
)

/** The emergency contact used by the call-only SOS feature. */
data class EmergencyContact(
    val name: String,
    val phoneNumber: String,
    val contactUri: String = "",
    val isConfigured: Boolean = false,
)

/** A device contact surfaced in the emergency-contact picker. */
data class ContactInfo(
    val id: String,
    val name: String,
    val phoneNumber: String,
    val photoUri: String? = null,
)

/** A launchable app surfaced in the floating-menu app picker. */
data class InstalledAppInfo(
    val packageName: String,
    val appName: String,
)

/** A user-added app shortcut shown in the floating menu. */
data class CustomAppShortcut(
    val packageName: String,
    val appName: String,
    val addedAt: Long = System.currentTimeMillis(),
)

/**
 * Actions available in the floating menu. Built-in actions are always present
 * and not removable; [AppShortcut]s are user-configurable.
 */
sealed interface FloatingMenuAction {
    val id: String

    data object VolumeUp : FloatingMenuAction { override val id = "vol_up" }
    data object VolumeDown : FloatingMenuAction { override val id = "vol_down" }
    data object Notification : FloatingMenuAction { override val id = "notif" }
    data object Sos : FloatingMenuAction { override val id = "sos" }
    data object Pause : FloatingMenuAction { override val id = "pause" }
    data object LockScreen : FloatingMenuAction { override val id = "lock" }

    data class AppShortcut(
        val packageName: String,
        val appName: String,
    ) : FloatingMenuAction {
        override val id: String get() = packageName
    }
}
