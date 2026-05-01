package com.drift.sleep.ui.drift.cards

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import com.drift.sleep.ui.theme.Amber1
import com.drift.sleep.ui.theme.BgDeep

@Composable
fun FogCard(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "fog")

    val offset1 by infiniteTransition.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(60000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "fog1"
    )

    val offset2 by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = -1f,
        animationSpec = infiniteRepeatable(
            animation = tween(90000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "fog2"
    )

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(BgDeep)
    ) {
        val w = size.width
        val h = size.height

        val center1 = Offset(w / 2f + offset1 * w * 0.4f, h * 0.45f)
        val center2 = Offset(w / 2f + offset2 * w * 0.4f, h * 0.55f)
        val radius  = w * 0.7f

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Amber1.copy(alpha = 0.06f), Amber1.copy(alpha = 0f)),
                center = center1,
                radius = radius
            ),
            radius = radius,
            center = center1
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Amber1.copy(alpha = 0.04f), Amber1.copy(alpha = 0f)),
                center = center2,
                radius = radius
            ),
            radius = radius,
            center = center2
        )
    }
}
