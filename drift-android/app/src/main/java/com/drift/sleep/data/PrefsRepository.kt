package com.drift.sleep.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.drift.sleep.audio.SoundType
import com.drift.sleep.ui.breath.BreathPattern
import com.drift.sleep.ui.breath.BreathPatterns
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore("drift_prefs")

data class SavedPrefs(
    val sound: SoundType,
    val volume: Float,
    val breathPattern: BreathPattern
)

class PrefsRepository(private val context: Context) {

    private val keySound   = stringPreferencesKey("sound")
    private val keyVolume  = floatPreferencesKey("volume")
    private val keyPattern = stringPreferencesKey("breath_pattern")

    suspend fun load(): SavedPrefs {
        val prefs = context.dataStore.data.first()
        val sound = runCatching {
            SoundType.valueOf(prefs[keySound] ?: "OFF")
        }.getOrDefault(SoundType.OFF)
        val volume = prefs[keyVolume] ?: 0.7f
        val pattern = when (prefs[keyPattern]) {
            "RESONANCE" -> BreathPatterns.Resonance
            "478"       -> BreathPatterns.Pattern478
            "BOX"       -> BreathPatterns.Box
            else        -> BreathPatterns.Resonance
        }
        return SavedPrefs(sound, volume, pattern)
    }

    suspend fun saveSound(type: SoundType) {
        context.dataStore.edit { it[keySound] = type.name }
    }

    suspend fun saveVolume(v: Float) {
        context.dataStore.edit { it[keyVolume] = v }
    }

    suspend fun saveBreathPattern(pattern: BreathPattern) {
        context.dataStore.edit {
            it[keyPattern] = when (pattern) {
                BreathPatterns.Resonance  -> "RESONANCE"
                BreathPatterns.Pattern478 -> "478"
                BreathPatterns.Box        -> "BOX"
                else -> "RESONANCE"
            }
        }
    }
}
