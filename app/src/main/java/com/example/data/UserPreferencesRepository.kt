package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.UserProfileSettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "chem_scan_prefs")

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val USER_NAME = stringPreferencesKey("user_name")
        val SENSITIVITY_FOCUS = stringPreferencesKey("sensitivity_focus")
        val LANGUAGE = stringPreferencesKey("app_language")
        val SHOW_DEMO_LABELS = booleanPreferencesKey("show_demo_labels")
        val SHOW_UNCERTAIN_DETAILS = booleanPreferencesKey("show_uncertain_details")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
    }

    val userSettingsFlow: Flow<UserProfileSettings> = context.dataStore.data.map { prefs ->
        val langCode = prefs[Keys.LANGUAGE] ?: AppLanguage.TR.code
        UserProfileSettings(
            userName = prefs[Keys.USER_NAME] ?: "Elif Kaya",
            sensitivityFocus = prefs[Keys.SENSITIVITY_FOCUS] ?: "Hassas Cilt",
            language = if (langCode == AppLanguage.EN.code) AppLanguage.EN else AppLanguage.TR,
            showDemoLabels = prefs[Keys.SHOW_DEMO_LABELS] ?: true,
            showUncertainDataDetails = prefs[Keys.SHOW_UNCERTAIN_DETAILS] ?: true,
            darkMode = prefs[Keys.DARK_MODE] ?: false
        )
    }

    suspend fun updateProfile(userName: String, sensitivityFocus: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.USER_NAME] = userName.trim().ifEmpty { "Misafir Kullanıcı" }
            prefs[Keys.SENSITIVITY_FOCUS] = sensitivityFocus
        }
    }

    suspend fun updateLanguage(language: AppLanguage) {
        context.dataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    suspend fun updateShowDemoLabels(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.SHOW_DEMO_LABELS] = enabled
        }
    }

    suspend fun updateShowUncertainDetails(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.SHOW_UNCERTAIN_DETAILS] = enabled
        }
    }

    suspend fun updateDarkMode(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.DARK_MODE] = enabled
        }
    }
}
