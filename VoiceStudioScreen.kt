package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AudioFile
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.SampleCatalog
import com.example.ui.RdLynxUiState
import com.example.ui.components.SectionTopHeader
import com.example.ui.components.StudioInfoCard

@Composable
fun VoiceStudioScreen(
    uiState: RdLynxUiState,
    onSelectPreset: (String) -> Unit,
    onTogglePreview: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val activePreset = SampleCatalog.voicePresets.find { it.id == uiState.selectedVoicePresetId }
        ?: SampleCatalog.voicePresets.first()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("voice_studio_screen"),
    ) {
        SectionTopHeader(
            title = stringResource(R.string.section_voice_studio),
            subtitle = "Vocal chain presets & sample booth",
            accentIsBlue = false,
            onBackClick = onBack,
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 880.dp),
                ) {
                    VoiceBoothCard(
                        presetName = activePreset.name,
                        presetProfile = activePreset.profile,
                        isPreviewActive = uiState.isVoicePreviewActive,
                        onTogglePreview = onTogglePreview,
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Sample Vocal Presets",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            items(SampleCatalog.voicePresets, key = { it.id }) { preset ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 880.dp)
                        .padding(bottom = 10.dp),
                ) {
                    StudioInfoCard(
                        title = preset.name,
                        subtitle = preset.profile,
                        badge = preset.clarityDb,
                        icon = Icons.Rounded.Tune,
                        accentIsBlue = false,
                        isSelected = preset.id == uiState.selectedVoicePresetId,
                        onClick = { onSelectPreset(preset.id) },
                        modifier = Modifier.testTag("voice_preset_${preset.id}"),
                    )
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 880.dp)
                        .padding(top = 10.dp, bottom = 8.dp),
                ) {
                    Text(
                        text = "Sample Voice Takes",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
            }

            items(SampleCatalog.voiceSamples, key = { it.id }) { track ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 880.dp)
                        .padding(bottom = 10.dp),
                ) {
                    StudioInfoCard(
                        title = track.title,
                        subtitle = track.format,
                        badge = track.duration,
                        icon = Icons.Rounded.AudioFile,
                        accentIsBlue = true,
                    )
                }
            }
        }
    }
}

@Composable
private fun VoiceBoothCard(
    presetName: String,
    presetProfile: String,
    isPreviewActive: Boolean,
    onTogglePreview: () -> Unit,
) {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val waveHeights = listOf(0.28f, 0.54f, 0.85f, 0.42f, 0.96f, 0.65f, 0.35f, 0.78f, 0.50f, 0.88f, 0.44f, 0.68f, 0.32f, 0.74f)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(
            1.dp,
            Brush.linearGradient(listOf(primary.copy(alpha = 0.75f), secondary.copy(alpha = 0.55f))),
        ),
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Rounded.GraphicEq,
                        contentDescription = null,
                        tint = primary,
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = presetName,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }

                Text(
                    text = if (isPreviewActive) "PREVIEW ON" else "READY",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (isPreviewActive) secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = presetProfile,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(modifier = Modifier.height(16.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
            ) {
                val barCount = waveHeights.size
                val slotWidth = size.width / barCount
                val barWidth = slotWidth * 0.52f
                waveHeights.forEachIndexed { index, ratio ->
                    val scaledRatio = if (isPreviewActive) (ratio * 0.95f).coerceAtLeast(0.25f) else ratio * 0.65f
                    val barHeight = size.height * scaledRatio
                    val x = index * slotWidth + (slotWidth - barWidth) / 2f
                    val y = (size.height - barHeight) / 2f
                    val barColor = if (index % 2 == 0) primary else secondary
                    drawRoundRect(
                        color = if (isPreviewActive) barColor else barColor.copy(alpha = 0.55f),
                        topLeft = Offset(x, y),
                        size = Size(barWidth, barHeight),
                        cornerRadius = CornerRadius(barWidth / 2f, barWidth / 2f),
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onTogglePreview,
                modifier = Modifier
                    .fillMaxWidth()
                    .minimumInteractiveComponentSize()
                    .testTag("voice_preview_toggle_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isPreviewActive) secondary else primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                ),
            ) {
                Icon(
                    imageVector = if (isPreviewActive) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                    contentDescription = null,
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isPreviewActive) "Stop Sample Preview" else "Preview Sample Chain",
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }
    }
}
