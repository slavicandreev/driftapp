package com.drift.sleep.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DriftColorScheme = darkColorScheme(
    primary = Amber1,
    onPrimary = BgDeep,
    secondary = Amber2,
    onSecondary = BgDeep,
    background = BgDeep,
    onBackground = TextMain,
    surface = Bg,
    onSurface = TextMain,
    outline = Line,
    surfaceVariant = AmberDim,
    onSurfaceVariant = TextDim
)

@Composable
fun DriftTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DriftColorScheme,
        content = content
    )
}
