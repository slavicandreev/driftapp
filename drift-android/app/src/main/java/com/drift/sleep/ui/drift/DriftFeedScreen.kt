package com.drift.sleep.ui.drift

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.drift.sleep.ui.drift.cards.*
import com.drift.sleep.ui.theme.TagStyle
import kotlinx.coroutines.delay

private sealed class DriftCard {
    object Candle : DriftCard()
    object Water  : DriftCard()
    object Ember  : DriftCard()
    object Fog    : DriftCard()
    data class Thought(val text: String) : DriftCard()
}

private val feedCards: List<DriftCard> = listOf(
    DriftCard.Candle,
    DriftCard.Water,
    DriftCard.Thought("a long road. a slow curve. nothing on either side."),
    DriftCard.Ember,
    DriftCard.Thought("stones at the bottom of a river. no sound but water."),
    DriftCard.Fog,
    DriftCard.Thought("wide field. tall grass. wind moving through it like a hand."),
    DriftCard.Candle,
    DriftCard.Thought("a small wooden boat. tied to a post. moving a little."),
    DriftCard.Water,
    DriftCard.Thought("snow on the roof of a house you've never been in."),
    DriftCard.Ember
)

@Composable
fun DriftFeedScreen(modifier: Modifier = Modifier) {
    val pagerState = rememberPagerState(pageCount = { feedCards.size })
    var hintVisible by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(4500)
        hintVisible = false
    }

    Box(modifier = modifier.fillMaxSize()) {
        VerticalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            when (val card = feedCards[page]) {
                is DriftCard.Candle      -> CandleCard()
                is DriftCard.Water       -> WaterCard()
                is DriftCard.Ember       -> EmberCard()
                is DriftCard.Fog         -> FogCard()
                is DriftCard.Thought     -> ThoughtCard(card.text)
            }
        }

        AnimatedVisibility(
            visible = hintVisible,
            enter = fadeIn(tween(600)),
            exit = fadeOut(tween(800)),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 80.dp)
        ) {
            Text(
                text = "swipe up",
                style = TagStyle,
                textAlign = TextAlign.Center
            )
        }
    }
}
