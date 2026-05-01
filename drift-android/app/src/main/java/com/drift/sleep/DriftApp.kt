package com.drift.sleep

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.drift.sleep.state.AppViewModel
import com.drift.sleep.state.Screen
import com.drift.sleep.ui.body.BodyScreen
import com.drift.sleep.ui.breath.BreathScreen
import com.drift.sleep.ui.components.SoundSheet
import com.drift.sleep.ui.components.TopBar
import com.drift.sleep.ui.drift.DriftFeedScreen
import com.drift.sleep.ui.info.InfoScreen
import com.drift.sleep.ui.intro.IntroScreen
import com.drift.sleep.ui.shuffle.ShuffleScreen
import com.drift.sleep.ui.theme.BgDeep
import com.drift.sleep.ui.theme.DriftTheme

@Composable
fun DriftApp(viewModel: AppViewModel = viewModel()) {
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()

    DriftTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BgDeep)
        ) {
            AnimatedContent(
                targetState = currentScreen,
                transitionSpec = {
                    fadeIn(tween(1200)) togetherWith fadeOut(tween(1200))
                },
                label = "screen_transition"
            ) { screen ->
                when (screen) {
                    Screen.Intro   -> IntroScreen(viewModel)
                    Screen.Drift   -> DriftFeedScreen()
                    Screen.Shuffle -> ShuffleScreen()
                    Screen.Breath  -> BreathScreen(viewModel)
                    Screen.Body    -> BodyScreen()
                    Screen.Info    -> {}
                }
            }

            if (currentScreen != Screen.Intro) {
                TopBar(viewModel = viewModel)
            }

            SoundSheet(viewModel = viewModel)
            InfoScreen(viewModel = viewModel)
        }
    }
}
