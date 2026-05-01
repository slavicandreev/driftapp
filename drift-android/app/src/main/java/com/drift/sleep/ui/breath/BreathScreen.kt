package com.drift.sleep.ui.breath

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.drift.sleep.state.AppViewModel
import com.drift.sleep.ui.theme.*

@Composable
fun BreathScreen(viewModel: AppViewModel) {
    val currentPattern by viewModel.breathPattern.collectAsStateWithLifecycle()

    val scale = remember { Animatable(0.5f) }
    var cueText by remember { mutableStateOf("in") }

    LaunchedEffect(currentPattern) {
        scale.snapTo(0.5f)
        while (true) {
            for (step in currentPattern) {
                cueText = step.text
                val targetScale = when (step.phase) {
                    Phase.INHALE -> 1.4f
                    Phase.HOLD   -> scale.value
                    Phase.EXHALE -> 0.5f
                }
                val easing = when (step.phase) {
                    Phase.HOLD -> LinearEasing
                    else       -> FastOutSlowInEasing
                }
                scale.animateTo(
                    targetValue = targetScale,
                    animationSpec = tween(
                        durationMillis = step.durationMs.toInt(),
                        easing = easing
                    )
                )
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(top = 8.dp)
        ) {
            PatternChip(
                label = "resonance",
                active = currentPattern == BreathPatterns.Resonance,
                onClick = { viewModel.setBreathPattern(BreathPatterns.Resonance) }
            )
            PatternChip(
                label = "4·7·8",
                active = currentPattern == BreathPatterns.Pattern478,
                onClick = { viewModel.setBreathPattern(BreathPatterns.Pattern478) }
            )
            PatternChip(
                label = "box",
                active = currentPattern == BreathPatterns.Box,
                onClick = { viewModel.setBreathPattern(BreathPatterns.Box) }
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(160.dp)
                    .scale(scale.value)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            colors = listOf(
                                Amber2.copy(alpha = 0.3f),
                                Amber1.copy(alpha = 0.05f)
                            )
                        )
                    )
                    .border(1.dp, Amber1.copy(alpha = 0.2f), CircleShape)
            )

            Spacer(Modifier.height(32.dp))

            Text(
                text = cueText,
                style = TextStyle(
                    fontFamily = CormorantFamily,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Light,
                    fontSize = 26.sp,
                    letterSpacing = (0.25f * 26).sp,
                    color = Amber1
                )
            )
        }

        val patternName = when (currentPattern) {
            BreathPatterns.Resonance  -> "resonance · 6 breaths/min"
            BreathPatterns.Pattern478 -> "4 · 7 · 8 pattern"
            BreathPatterns.Box        -> "box breathing"
            else -> ""
        }
        Text(
            text = patternName,
            style = ButtonStyle.copy(fontSize = 9.sp, color = TextDim)
        )
    }
}

@Composable
private fun PatternChip(label: String, active: Boolean, onClick: () -> Unit) {
    val borderColor = if (active) Amber2 else Line
    val textColor   = if (active) Amber1 else TextDim

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .border(1.dp, borderColor, RoundedCornerShape(4.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = ButtonStyle.copy(fontSize = 9.sp, color = textColor)
        )
    }
}
