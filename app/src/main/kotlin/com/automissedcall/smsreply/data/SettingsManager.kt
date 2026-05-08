package com.automissedcall.smsreply.data

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "settings")

@Singleton
class SettingsManager @Inject constructor(@ApplicationContext context: Context) {
    private val dataStore = context.dataStore

    companion object {
        val ENABLED = booleanPreferencesKey("enabled")
        val CUSTOM_MESSAGE = stringPreferencesKey("custom_message")
        val DELAY_MINUTES = intPreferencesKey("delay_minutes")
        val EXCLUDE_UNKNOWN = booleanPreferencesKey("exclude_unknown")
        val EXCLUDE_CONTACTS = booleanPreferencesKey("exclude_contacts")
        val WHITELIST = stringSetPreferencesKey("whitelist")
    }

    val settingsFlow: Flow<AppSettings> = dataStore.data.map { preferences ->
        AppSettings(
            enabled = preferences[ENABLED] ?: true,
            message = preferences[CUSTOM_MESSAGE] ?: "Sorry, I missed your call. I will contact you soon.",
            delayMinutes = preferences[DELAY_MINUTES] ?: 0,
            excludeUnknown = preferences[EXCLUDE_UNKNOWN] ?: false,
            excludeContacts = preferences[EXCLUDE_CONTACTS] ?: false,
            whitelist = preferences[WHITELIST] ?: emptySet()
        )
    }

    suspend fun updateSettings(settings: AppSettings) {
        dataStore.edit { preferences ->
            preferences[ENABLED] = settings.enabled
            preferences[CUSTOM_MESSAGE] = settings.message
            preferences[DELAY_MINUTES] = settings.delayMinutes
            preferences[EXCLUDE_UNKNOWN] = settings.excludeUnknown
            preferences[EXCLUDE_CONTACTS] = settings.excludeContacts
            preferences[WHITELIST] = settings.whitelist
        }
    }
}

data class AppSettings(
    val enabled: Boolean,
    val message: String,
    val delayMinutes: Int,
    val excludeUnknown: Boolean,
    val excludeContacts: Boolean,
    val whitelist: Set<String>
)
