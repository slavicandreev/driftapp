package com.drift.sleep.ui.intro

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.drift.sleep.state.AppViewModel
import com.drift.sleep.state.Screen
import com.drift.sleep.ui.theme.*

private data class ModeEntry(
    val screen: Screen,
    val title: String,
    val desc: String
)

private val modes = listOf(
    ModeEntry(Screen.Drift,   "drift",   "slow visual feed — like doomscrolling, but calm"),
    ModeEntry(Screen.Shuffle, "shuffle", "random images for your mind — cognitive shuffle"),
    ModeEntry(Screen.Breath,  "breath",  "paced breathing — resonance, 4·7·8, or box"),
    ModeEntry(Screen.Body,    "body",    "progressive muscle relaxation — feet to face")
)

@Composable
fun IntroScreen(viewModel: AppViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "drift",
            style = TextStyle(
                fontFamily = CormorantFamily,
                fontWeight = FontWeight.Light,
                fontSize = 52.sp,
                letterSpacing = (0.4f * 52).sp,
                color = Amber1
            )
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = "four ways down\npick one",
            style = TagStyle,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(32.dp))

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            modes.forEach { mode ->
                ModeButton(
                    title = mode.title,
                    desc = mode.desc,
                    onClick = { viewModel.go(mode.screen) }
                )
            }
        }
    }
}

@Composable
private fun ModeButton(title: String, desc: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .widthIn(max = 280.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(4.dp))
            .border(1.dp, Line, RoundedCornerShape(4.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Column {
            Text(
                text = title,
                style = ButtonStyle.copy(color = Amber1)
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = desc,
                style = BodyStyle.copy(
                    color = TextDim,
                    fontSize = 11.sp
                )
            )
        }
    }
}
