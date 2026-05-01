package com.drift.sleep.ui.shuffle

import androidx.compose.animation.*
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.drift.sleep.ui.theme.*
import kotlinx.coroutines.delay

private val SHUFFLE_WORDS = listOf(
    "apple", "wheelbarrow", "chair", "river", "candle", "envelope", "hammer", "feather",
    "bucket", "telescope", "blanket", "anchor", "lantern", "ladder", "compass", "barrel",
    "lighthouse", "shovel", "kettle", "rope", "stone", "leaf", "bridge", "gate",
    "window", "door", "table", "book", "pen", "clock", "mirror", "cup", "jar", "bottle",
    "key", "lock", "bell", "drum", "horn", "pipe", "wheel", "axle", "nail", "bolt",
    "ring", "thread", "needle", "button", "ribbon", "fabric", "wool", "silk", "wood",
    "bark", "root", "branch", "seed", "pod", "shell", "pebble", "sand", "dust", "foam",
    "cloud", "fog", "mist", "shadow", "flame", "ember", "ash", "smoke", "rain", "snow",
    "ice", "puddle", "stream", "pond", "lake", "hill", "valley", "cliff", "cave", "path",
    "field", "meadow", "forest", "clearing", "barn"
)

@Composable
fun ShuffleScreen() {
    var word by remember { mutableStateOf(SHUFFLE_WORDS.random()) }
    var hintVisible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(500)
        hintVisible = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp)
    ) {
        AnimatedVisibility(
            visible = hintVisible,
            modifier = Modifier.align(Alignment.TopCenter),
            enter = fadeIn()
        ) {
            Text(
                text = "picture this thing for a moment.\nthen tap for the next.",
                style = TagStyle.copy(letterSpacing = (0.3f * 11).sp),
                textAlign = TextAlign.Center
            )
        }

        AnimatedContent(
            targetState = word,
            transitionSpec = { fadeIn() togetherWith fadeOut() },
            modifier = Modifier.align(Alignment.Center),
            label = "shuffle_word"
        ) { target ->
            Text(
                text = target,
                style = ShuffleWordStyle,
                textAlign = TextAlign.Center
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .clip(RoundedCornerShape(4.dp))
                .border(1.dp, Line, RoundedCornerShape(4.dp))
                .clickable {
                    val next = SHUFFLE_WORDS.filter { it != word }.random()
                    word = next
                }
                .padding(horizontal = 32.dp, vertical = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "next",
                style = ButtonStyle.copy(fontSize = 9.sp, letterSpacing = (0.4f * 9).sp)
            )
        }
    }
}
