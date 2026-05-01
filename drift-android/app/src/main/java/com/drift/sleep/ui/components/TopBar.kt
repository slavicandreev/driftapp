package com.drift.sleep.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.drift.sleep.state.AppViewModel

@Composable
fun TopBar(viewModel: AppViewModel, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        DriftIconButton(
            label = "‹",
            onClick = { viewModel.goHome() }
        )
        Spacer(Modifier.weight(1f))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            DriftIconButton(
                label = "♪",
                onClick = { viewModel.toggleSoundSheet() }
            )
            DriftIconButton(
                label = "i",
                onClick = { viewModel.toggleInfo() }
            )
        }
    }
}
