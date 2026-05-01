package com.drift.sleep.ui.body

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.drift.sleep.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun BodyScreen() {
    var currentText by remember { mutableStateOf(bodyScript.first().text) }
    var currentIndex by remember { mutableIntStateOf(0) }
    val cueAlpha = remember { Animatable(1f) }

    LaunchedEffect(Unit) {
        bodyScript.forEachIndexed { i, step ->
            cueAlpha.animateTo(0f, tween(800))
            currentText = step.text
            currentIndex = i
            cueAlpha.animateTo(1f, tween(800))
            delay(step.durationMs)
        }
        cueAlpha.animateTo(0f, tween(1200))
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 40.dp)
        ) {
            Text(
                text = currentText,
                style = TextStyle(
                    fontFamily = CormorantFamily,
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Light,
                    fontSize = 24.sp,
                    color = Amber1,
                    lineHeight = 38.sp
                ),
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .alpha(cueAlpha.value)
                    .widthIn(max = 280.dp)
            )

            Spacer(Modifier.height(24.dp))

            Text(
                text = "${currentIndex + 1} · ${bodyScript.size}",
                style = ButtonStyle.copy(
                    fontSize = 9.sp,
                    color = TextFaint
                ),
                modifier = Modifier.alpha(cueAlpha.value)
            )
        }
    }
}
