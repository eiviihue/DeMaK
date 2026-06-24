package com.demak.app.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

/** Single app-wide preferences DataStore (settings, calibration, emergency contact, shortcuts). */
val Context.demakDataStore: DataStore<Preferences> by preferencesDataStore(name = "demak_prefs")
