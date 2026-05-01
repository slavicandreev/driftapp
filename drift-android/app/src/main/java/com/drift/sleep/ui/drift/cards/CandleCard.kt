package com.drift.sleep.ui.drift.cards

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.drift.sleep.ui.theme.Amber1
import com.drift.sleep.ui.theme.Amber2
import com.drift.sleep.ui.theme.BgDeep

@Composable
fun CandleCard(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "candle")

    val flickerScale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = keyframes {
                durationMillis = 2400
                0.9f  at 0    using FastOutSlowInEasing
                1.1f  at 600  using FastOutSlowInEasing
                0.95f at 1200 using FastOutSlowInEasing
                1.05f at 1800 using FastOutSlowInEasing
                0.9f  at 2400
            },
            repeatMode = RepeatMode.Restart
        ),
        label = "flicker_scale"
    )

    val flickerOffsetX by infiniteTransition.animateFloat(
        initialValue = -2f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flicker_x"
    )

    val glowScale by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_scale"
    )

    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.12f,
        targetValue = 0.22f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_alpha"
    )

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(BgDeep)
    ) {
        val cx = size.width / 2f
        val cy = size.height / 2f

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF1A0F06), BgDeep),
                center = Offset(cx, cy),
                radius = size.width * 0.7f
            ),
            radius = size.width * 0.7f,
            center = Offset(cx, cy)
        )

        val candleW   = 28.dp.toPx()
        val candleH   = 120.dp.toPx()
        val candleTop = cy + 20.dp.toPx()
        val candleLeft = cx - candleW / 2f

        drawRoundRect(
            brush = Brush.verticalGradient(
                colors = listOf(Amber1, Color(0xFF3D1500)),
                startY = candleTop,
                endY = candleTop + candleH
            ),
            topLeft = Offset(candleLeft, candleTop),
            size = Size(candleW, candleH),
            cornerRadius = CornerRadius(4.dp.toPx())
        )

        drawLine(
            color = Color(0xFF0A0604),
            start = Offset(cx, candleTop - 8.dp.toPx()),
            end   = Offset(cx, candleTop),
            strokeWidth = 1.5f.dp.toPx()
        )

        val flameCx = cx + flickerOffsetX.dp.toPx()
        val flameCy = candleTop - 8.dp.toPx()

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xFFFFFFCC).copy(alpha = 0.9f),
                    Amber1.copy(alpha = 0.6f),
                    Color(0xFFFF6600).copy(alpha = 0f)
                ),
                center = Offset(flameCx, flameCy),
                radius = 18.dp.toPx() * flickerScale
            ),
            radius = 18.dp.toPx() * flickerScale,
            center = Offset(flameCx, flameCy)
        )

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    Amber2.copy(alpha = glowAlpha),
                    Color.Transparent
                ),
                center = Offset(flameCx, flameCy),
                radius = 80.dp.toPx() * glowScale
            ),
            radius = 80.dp.toPx() * glowScale,
            center = Offset(flameCx, flameCy)
        )
    }
}
