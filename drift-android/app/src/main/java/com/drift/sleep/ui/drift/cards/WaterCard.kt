package com.drift.sleep.ui.drift.cards

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.drift.sleep.ui.theme.Amber1
import com.drift.sleep.ui.theme.BgDeep

private const val RIPPLE_COUNT = 5
private const val RIPPLE_DURATION_MS = 7000

@Composable
fun WaterCard(modifier: Modifier = Modifier) {
    val rippleAnimatables = remember { List(RIPPLE_COUNT) { i -> Animatable(i.toFloat() / RIPPLE_COUNT) } }

    rippleAnimatables.forEachIndexed { i, anim ->
        LaunchedEffect(i) {
            while (true) {
                anim.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = ((1f - anim.value) * RIPPLE_DURATION_MS).toInt().coerceAtLeast(1),
                        easing = LinearEasing
                    )
                )
                anim.snapTo(0f)
                anim.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(RIPPLE_DURATION_MS, easing = LinearEasing)
                )
            }
        }
    }

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(BgDeep)
    ) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val maxRadius = 300.dp.toPx()
        val minRadius = 10.dp.toPx()

        rippleAnimatables.forEach { anim ->
            val p = anim.value
            val radius = minRadius + p * (maxRadius - minRadius)
            val alpha  = 0.6f * (1f - p)
            drawCircle(
                color = Amber1.copy(alpha = alpha * 0.15f),
                radius = radius,
                center = center,
                style = Stroke(width = 1.dp.toPx())
            )
        }
    }
}
