package com.byteblox.app.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.byteblox.app.audio.AudioSettings
import com.byteblox.app.ui.theme.ThemePreference
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "byteblox_prefs")

data class UserPreferences(
    val currentUserId: String? = null,
    val themePreference: ThemePreference = ThemePreference.AUTO_BY_SCREEN,
    val darkModeEnabled: Boolean = true,
    val audioSettings: AudioSettings = AudioSettings(),
    val reducedMotion: Boolean = false,
    val captionsEnabled: Boolean = true
)

class PreferencesManager(private val context: Context) {

    private object Keys {
        val CURRENT_USER_ID = stringPreferencesKey("current_user_id")
        val THEME_PREF = stringPreferencesKey("theme_pref")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val MUSIC_ENABLED = booleanPreferencesKey("music_enabled")
        val SFX_ENABLED = booleanPreferencesKey("sfx_enabled")
        val MUSIC_VOLUME = floatPreferencesKey("music_volume")
        val SFX_VOLUME = floatPreferencesKey("sfx_volume")
        val SILENT_MODE = booleanPreferencesKey("silent_mode")
        val TTS_ENABLED = booleanPreferencesKey("tts_enabled")
        val TTS_SPEECH_RATE = floatPreferencesKey("tts_speech_rate")
        val REDUCED_MOTION = booleanPreferencesKey("reduced_motion")
        val CAPTIONS_ENABLED = booleanPreferencesKey("captions_enabled")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val themeStr = prefs[Keys.THEME_PREF] ?: ThemePreference.AUTO_BY_SCREEN.name
        val themePref = runCatching { ThemePreference.valueOf(themeStr) }
            .getOrDefault(ThemePreference.AUTO_BY_SCREEN)
        UserPreferences(
            currentUserId = prefs[Keys.CURRENT_USER_ID],
            themePreference = themePref,
            darkModeEnabled = prefs[Keys.DARK_MODE] ?: true,
            audioSettings = AudioSettings(
                musicEnabled = prefs[Keys.MUSIC_ENABLED] ?: true,
                sfxEnabled = prefs[Keys.SFX_ENABLED] ?: true,
                musicVolume = prefs[Keys.MUSIC_VOLUME] ?: 0.55f,
                sfxVolume = prefs[Keys.SFX_VOLUME] ?: 0.8f,
                silentMode = prefs[Keys.SILENT_MODE] ?: false,
                ttsEnabled = prefs[Keys.TTS_ENABLED] ?: true,
                ttsSpeechRate = prefs[Keys.TTS_SPEECH_RATE] ?: 1.0f
            ),
            reducedMotion = prefs[Keys.REDUCED_MOTION] ?: false,
            captionsEnabled = prefs[Keys.CAPTIONS_ENABLED] ?: true
        )
    }

    suspend fun setCurrentUserId(userId: String?) {
        context.dataStore.edit { prefs ->
            if (userId == null) prefs.remove(Keys.CURRENT_USER_ID)
            else prefs[Keys.CURRENT_USER_ID] = userId
        }
    }

    suspend fun setThemePreference(pref: ThemePreference) {
        context.dataStore.edit { it[Keys.THEME_PREF] = pref.name }
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DARK_MODE] = enabled }
    }

    suspend fun updateAudio(transform: (AudioSettings) -> AudioSettings) {
        context.dataStore.edit { prefs ->
            val current = AudioSettings(
                musicEnabled = prefs[Keys.MUSIC_ENABLED] ?: true,
                sfxEnabled = prefs[Keys.SFX_ENABLED] ?: true,
                musicVolume = prefs[Keys.MUSIC_VOLUME] ?: 0.55f,
                sfxVolume = prefs[Keys.SFX_VOLUME] ?: 0.8f,
                silentMode = prefs[Keys.SILENT_MODE] ?: false,
                ttsEnabled = prefs[Keys.TTS_ENABLED] ?: true,
                ttsSpeechRate = prefs[Keys.TTS_SPEECH_RATE] ?: 1.0f
            )
            val updated = transform(current)
            prefs[Keys.MUSIC_ENABLED] = updated.musicEnabled
            prefs[Keys.SFX_ENABLED] = updated.sfxEnabled
            prefs[Keys.MUSIC_VOLUME] = updated.musicVolume
            prefs[Keys.SFX_VOLUME] = updated.sfxVolume
            prefs[Keys.SILENT_MODE] = updated.silentMode
            prefs[Keys.TTS_ENABLED] = updated.ttsEnabled
            prefs[Keys.TTS_SPEECH_RATE] = updated.ttsSpeechRate
        }
    }

    suspend fun setReducedMotion(enabled: Boolean) {
        context.dataStore.edit { it[Keys.REDUCED_MOTION] = enabled }
    }

    suspend fun setCaptionsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.CAPTIONS_ENABLED] = enabled }
    }
}
