package com.drift.sleep.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.drift.sleep.audio.SoundType
import com.drift.sleep.state.AppViewModel
import com.drift.sleep.ui.theme.*
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun SoundSheet(viewModel: AppViewModel) {
    val open by viewModel.soundSheetOpen.collectAsStateWithLifecycle()
    val currentSound by viewModel.currentSound.collectAsStateWithLifecycle()
    val volume by viewModel.volume.collectAsStateWithLifecycle()

    AnimatedVisibility(
        visible = open,
        enter = slideInVertically(initialOffsetY = { it }),
        exit = slideOutVertically(targetOffsetY = { it })
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(onClick = { viewModel.closeSoundSheet() })
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .background(Bg)
                    .padding(horizontal = 24.dp)
                    .padding(top = 24.dp, bottom = 40.dp)
                    .clickable(enabled = false, onClick = {})
            ) {
                Text(
                    text = "sound",
                    style = TagStyle,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SoundType.entries.forEach { type ->
                        SoundChip(
                            label = type.name.lowercase(),
                            active = currentSound == type,
                            onClick = { viewModel.setSound(type) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "vol",
                        style = TagStyle,
                        modifier = Modifier.width(32.dp)
                    )
                    Slider(
                        value = volume,
                        onValueChange = { viewModel.setVolume(it) },
                        modifier = Modifier.weight(1f),
                        colors = SliderDefaults.colors(
                            thumbColor = Amber1,
                            activeTrackColor = Amber2,
                            inactiveTrackColor = Line
                        ),
                        thumb = {
                            Box(
                                Modifier
                                    .size(14.dp)
                                    .background(Amber1, RoundedCornerShape(7.dp))
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun SoundChip(
    label: String,
    active: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = if (active) Amber2 else Line
    val textColor   = if (active) Amber1 else TextDim
    val bgColor     = if (active) AmberDim.copy(alpha = 0.3f) else Color.Transparent

    Box(
        modifier = modifier
            .height(36.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(4.dp))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = ButtonStyle.copy(color = textColor),
            fontSize = 10.sp
        )
    }
}
