package com.demak.app.service.locale

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Switches the app language at runtime using the AndroidX per-app locale API,
 * which handles persistence and Activity recreation (with backport below API 33).
 */
@Singleton
class LocaleManager @Inject constructor() {

    /** @param language "id" or "en". */
    fun setLanguage(language: String) {
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(language))
    }

    fun currentLanguage(): String {
        val locales = AppCompatDelegate.getApplicationLocales()
        return if (locales.isEmpty) "id" else locales[0]?.language ?: "id"
    }
}
