package com.drift.sleep.ui.drift.cards

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import com.drift.sleep.ui.theme.BgDeep
import kotlinx.coroutines.android.awaitFrame
import kotlin.random.Random

private class EmberParticle(canvasW: Float, canvasH: Float) {
    var x: Float = 0f
    var y: Float = 0f
    var lifetime: Float = 0f
    var maxLife: Float = 0f
    var driftX: Float = 0f
    var speed: Float = 0f
    var canvasWidth: Float = canvasW
    var canvasHeight: Float = canvasH

    init { reset() }

    fun reset() {
        x = Random.nextFloat() * canvasWidth
        y = canvasHeight + Random.nextFloat() * 20f
        maxLife  = (12f + Random.nextFloat() * 10f)
        lifetime = Random.nextFloat() * maxLife
        driftX   = (Random.nextFloat() - 0.5f) * 80f
        speed    = canvasHeight / maxLife
    }

    fun update(dt: Float) {
        lifetime += dt
        if (lifetime >= maxLife) reset().also { lifetime = 0f }
    }

    fun alpha(): Float {
        val t = lifetime / maxLife
        return when {
            t < 0.1f -> t / 0.1f
            t > 0.9f -> (1f - t) / 0.1f
            else     -> 1f
        }
    }

    fun currentPos(): Offset {
        val t = lifetime / maxLife
        return Offset(
            x = x + driftX * t,
            y = y - speed * lifetime
        )
    }
}

@Composable
fun EmberCard(modifier: Modifier = Modifier) {
    var width  by remember { mutableFloatStateOf(1f) }
    var height by remember { mutableFloatStateOf(1f) }
    val particles = remember { mutableStateListOf<EmberParticle>() }
    var frame by remember { mutableLongStateOf(0L) }

    LaunchedEffect(Unit) {
        var lastNanos = 0L
        while (true) {
            val now = awaitFrame()
            if (lastNanos != 0L && width > 1f) {
                val dt = (now - lastNanos) / 1_000_000_000f
                if (particles.size < 30) {
                    repeat(30 - particles.size) { particles.add(EmberParticle(width, height)) }
                }
                particles.forEach { it.update(dt) }
                frame = now
            }
            lastNanos = now
        }
    }

    Canvas(
        modifier = modifier
            .fillMaxSize()
            .background(BgDeep)
    ) {
        width  = size.width
        height = size.height

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF3D1500).copy(alpha = 0.6f), Color.Transparent)
            )
        )

        @Suppress("UNUSED_EXPRESSION") frame
        particles.forEach { p ->
            val pos   = p.currentPos()
            val alpha = p.alpha()
            if (pos.y < height + 10 && pos.y > -10) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFFB347).copy(alpha = alpha),
                            Color.Transparent
                        ),
                        center = pos,
                        radius = 3.dp.toPx()
                    ),
                    radius = 3.dp.toPx(),
                    center = pos
                )
            }
        }
    }
}
