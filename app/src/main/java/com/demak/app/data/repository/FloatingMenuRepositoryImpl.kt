package com.demak.app.data.repository

import android.content.Context
import android.content.Intent
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import com.demak.app.data.model.CustomAppShortcut
import com.demak.app.data.model.InstalledAppInfo
import com.demak.app.domain.contract.FloatingMenuRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FloatingMenuRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    private val dataStore: DataStore<Preferences>,
) : FloatingMenuRepository {

    private companion object {
        // Package names never contain '|', so it is a safe encode delimiter.
        const val SEP = "|"
        const val SEP_LIMIT = 2
    }

    private val customAppsKey = stringSetPreferencesKey("custom_apps")

    override fun getCustomApps(): Flow<List<CustomAppShortcut>> = dataStore.data.map { p ->
        (p[customAppsKey] ?: emptySet()).mapNotNull { encoded ->
            val parts = encoded.split(SEP, limit = SEP_LIMIT)
            if (parts.size == SEP_LIMIT) {
                CustomAppShortcut(packageName = parts[0], appName = parts[1])
            } else {
                null
            }
        }.sortedBy { it.appName.lowercase() }
    }

    override fun getInstalledApps(): List<InstalledAppInfo> {
        val pm = context.packageManager
        val intent = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)
        val activities = pm.queryIntentActivities(intent, 0)
        return activities.mapNotNull { ri ->
            val pkg = ri.activityInfo?.packageName ?: return@mapNotNull null
            if (pkg == context.packageName) return@mapNotNull null
            InstalledAppInfo(packageName = pkg, appName = ri.loadLabel(pm).toString())
        }.distinctBy { it.packageName }.sortedBy { it.appName.lowercase() }
    }

    override suspend fun addApp(packageName: String, appName: String) {
        dataStore.edit { p ->
            val current = (p[customAppsKey] ?: emptySet()).toMutableSet()
            current.removeAll { it.substringBefore(SEP) == packageName }
            current.add("$packageName$SEP$appName")
            p[customAppsKey] = current
        }
    }

    override suspend fun removeApp(packageName: String) {
        dataStore.edit { p ->
            val current = (p[customAppsKey] ?: emptySet()).toMutableSet()
            current.removeAll { it.substringBefore(SEP) == packageName }
            p[customAppsKey] = current
        }
    }
}
