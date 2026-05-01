package com.drift.sleep.ui.info

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.drift.sleep.state.AppViewModel
import com.drift.sleep.ui.theme.*

private data class StudyCard(val title: String, val body: String)

private val studyCards = listOf(
    StudyCard(
        "cognitive shuffle",
        "Luc Beaudoin's Serial Diverse Imagining technique interrupts the brain's problem-solving mode by forcing it to visualize a rapid sequence of unrelated, emotionally-neutral objects. This breaks the ruminative loop that keeps racing minds awake."
    ),
    StudyCard(
        "slow breathing",
        "Breathing at 5–6 cycles per minute stimulates vagal tone and shifts the autonomic nervous system toward parasympathetic dominance. The 4-7-8 pattern adds a CO₂ build-up effect that further promotes drowsiness. Box breathing synchronizes heart rate variability."
    ),
    StudyCard(
        "progressive release",
        "Jacobson's Progressive Muscle Relaxation (1929) reduces physiological arousal by systematically tensing and releasing muscle groups. The contrast between tension and release deepens awareness of relaxation and lowers overall sympathetic nervous system activation."
    ),
    StudyCard(
        "pink and brown noise",
        "Broadband noise masks environmental sounds that disrupt sleep onset. Pink noise (equal energy per octave) and brown noise (more bass) are perceived as more pleasant than white noise. Studies show pink noise enhances slow-wave sleep and memory consolidation."
    ),
    StudyCard(
        "why no \"sleepy\" content",
        "Meditation apps, ASMR, sleep stories — all require attention. Drift's visual content (candle, water, fog, embers) is abstract and slow precisely because it provides just enough stimulus to occupy the senses without engaging narrative or emotional processing."
    ),
    StudyCard(
        "warm dim screen",
        "Blue-wavelength light (450–490 nm) suppresses melatonin production by signaling daylight to the suprachiasmatic nucleus. Drift's amber palette stays entirely in the 580–700 nm range. Full-screen low brightness further reduces lux exposure."
    )
)

@Composable
fun InfoScreen(viewModel: AppViewModel) {
    val open by viewModel.infoOpen.collectAsStateWithLifecycle()

    AnimatedVisibility(
        visible = open,
        enter = slideInVertically(initialOffsetY = { it }),
        exit = slideOutVertically(targetOffsetY = { it })
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BgDeep)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(top = 56.dp, bottom = 40.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = "why this works",
                        style = TextStyle(
                            fontFamily = CormorantFamily,
                            fontWeight = FontWeight.Light,
                            fontSize = 28.sp,
                            color = Amber1
                        )
                    )
                    Text(text = "the science behind drift", style = TagStyle)
                }
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .border(1.dp, Line, CircleShape)
                        .clickable { viewModel.closeInfo() },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "×",
                        style = TextStyle(
                            fontFamily = InterFamily,
                            fontSize = 18.sp,
                            color = TextMain
                        )
                    )
                }
            }

            Spacer(Modifier.height(32.dp))

            studyCards.forEach { card ->
                InfoCard(card)
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun InfoCard(card: StudyCard) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Line, RoundedCornerShape(4.dp))
            .padding(16.dp)
    ) {
        Text(
            text = card.title,
            style = TextStyle(
                fontFamily = CormorantFamily,
                fontStyle = FontStyle.Italic,
                fontSize = 16.sp,
                color = Amber1
            )
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = card.body,
            style = BodyStyle.copy(
                fontSize = 12.sp,
                lineHeight = 21.sp
            )
        )
    }
}
