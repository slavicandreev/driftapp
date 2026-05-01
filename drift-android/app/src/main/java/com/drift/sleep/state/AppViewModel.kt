package com.drift.sleep.state

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.drift.sleep.audio.NoiseEngine
import com.drift.sleep.audio.SoundType
import com.drift.sleep.data.PrefsRepository
import com.drift.sleep.ui.breath.BreathPattern
import com.drift.sleep.ui.breath.BreathPatterns
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = PrefsRepository(application)
    val noiseEngine = NoiseEngine()

    private val _currentScreen = MutableStateFlow<Screen>(Screen.Intro)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    private val _infoOpen = MutableStateFlow(false)
    val infoOpen: StateFlow<Boolean> = _infoOpen.asStateFlow()

    private val _soundSheetOpen = MutableStateFlow(false)
    val soundSheetOpen: StateFlow<Boolean> = _soundSheetOpen.asStateFlow()

    private val _currentSound = MutableStateFlow(SoundType.OFF)
    val currentSound: StateFlow<SoundType> = _currentSound.asStateFlow()

    private val _volume = MutableStateFlow(0.7f)
    val volume: StateFlow<Float> = _volume.asStateFlow()

    private val _breathPattern = MutableStateFlow<BreathPattern>(BreathPatterns.Resonance)
    val breathPattern: StateFlow<BreathPattern> = _breathPattern.asStateFlow()

    init {
        viewModelScope.launch {
            val saved = prefs.load()
            _currentSound.value = saved.sound
            _volume.value = saved.volume
            _breathPattern.value = saved.breathPattern
            noiseEngine.setVolume(saved.volume)
            // Don't auto-start: app always opens to Intro where audio is silent
        }
    }

    fun go(screen: Screen) {
        _currentScreen.value = screen
        if (screen == Screen.Intro) {
            noiseEngine.stop()
            _currentSound.value = SoundType.OFF
            viewModelScope.launch { prefs.saveSound(SoundType.OFF) }
        }
    }

    fun goHome() = go(Screen.Intro)

    fun toggleInfo() { _infoOpen.value = !_infoOpen.value }
    fun closeInfo()  { _infoOpen.value = false }

    fun toggleSoundSheet() { _soundSheetOpen.value = !_soundSheetOpen.value }
    fun closeSoundSheet()  { _soundSheetOpen.value = false }

    fun setSound(type: SoundType) {
        _currentSound.value = type
        if (type == SoundType.OFF) noiseEngine.stop() else noiseEngine.start(type)
        viewModelScope.launch { prefs.saveSound(type) }
    }

    fun setVolume(v: Float) {
        _volume.value = v
        noiseEngine.setVolume(v)
        viewModelScope.launch { prefs.saveVolume(v) }
    }

    fun setBreathPattern(pattern: BreathPattern) {
        _breathPattern.value = pattern
        viewModelScope.launch { prefs.saveBreathPattern(pattern) }
    }

    override fun onCleared() {
        super.onCleared()
        noiseEngine.release()
    }
}
