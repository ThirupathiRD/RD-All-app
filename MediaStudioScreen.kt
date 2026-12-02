package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoFixHigh
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PermMedia
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.SampleCatalog
import com.example.model.MediaCategory
import com.example.ui.RdLynxUiState
import com.example.ui.components.SectionTopHeader
import com.example.ui.components.StudioInfoCard

@Composable
fun MediaStudioScreen(
    uiState: RdLynxUiState,
    onSelectCategory: (MediaCategory) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val filteredProjects = if (uiState.selectedMediaCategory == MediaCategory.ALL) {
        SampleCatalog.mediaProjects
    } else {
        SampleCatalog.mediaProjects.filter { it.category == uiState.selectedMediaCategory }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .testTag("media_studio_screen"),
    ) {
        SectionTopHeader(
            title = stringResource(R.string.section_media_studio),
            subtitle = "Sample timeline drafts & asset deck",
            accentIsBlue = false,
            onBackClick = onBack,
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("media_studio_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 880.dp),
                ) {
                    MediaPreviewDeckCard()

                    Spacer(modifier = Modifier.height(18.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(MediaCategory.entries) { category ->
                            val isSelected = category == uiState.selectedMediaCategory
                            FilterChip(
                                selected = isSelected,
                                onClick = { onSelectCategory(category) },
                                label = {
                                    Text(
                                        text = category.label,
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("media_filter_${category.name.lowercase()}"),
                                shape = RoundedCornerShape(12.dp),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                    containerColor = MaterialTheme.colorScheme.surfaceVariant,
                                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = isSelected,
                                    borderColor = MaterialTheme.colorScheme.outline,
                                    selectedBorderColor = MaterialTheme.colorScheme.primary,
                                ),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Sample Projects",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }

            items(filteredProjects, key = { it.id }) { project ->
                val icon = when (project.category) {
                    MediaCategory.VIDEO -> Icons.Rounded.Movie
                    MediaCategory.AUDIO -> Icons.Rounded.MusicNote
                    MediaCategory.MOTION -> Icons.Rounded.AutoFixHigh
                    MediaCategory.ALL -> Icons.Rounded.PermMedia
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 880.dp)
                        .padding(bottom = 10.dp),
                ) {
                    StudioInfoCard(
                        title = project.title,
                        subtitle = "${project.category.label} • ${project.resolutionOrFormat}",
                        badge = project.duration,
                        icon = icon,
                        accentIsBlue = project.category == MediaCategory.AUDIO,
                    )
                }
            }
        }
    }
}

@Composable
private fun MediaPreviewDeckCard() {
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        border = BorderStroke(
            1.dp,
            Brush.linearGradient(listOf(primary.copy(alpha = 0.75f), secondary.copy(alpha = 0.75f))),
        ),
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Sample Timeline Board",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = "4K HDR",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Visual sample multi-track timeline bars
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                TimelineTrackRow(label = "V1", fillFraction = 0.85f, isBlue = false)
                TimelineTrackRow(label = "A1", fillFraction = 0.68f, isBlue = true)
                TimelineTrackRow(label = "FX", fillFraction = 0.45f, isBlue = false)
            }
        }
    }
}

@Composable
private fun TimelineTrackRow(
    label: String,
    fillFraction: Float,
    isBlue: Boolean,
) {
    val trackColor = if (isBlue) {
        MaterialTheme.colorScheme.secondary
    } else {
        MaterialTheme.colorScheme.primary
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.width(28.dp),
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .height(20.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(MaterialTheme.colorScheme.background),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fillFraction)
                    .height(20.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(
                                trackColor.copy(alpha = 0.85f),
                                trackColor.copy(alpha = 0.35f),
                            ),
                        ),
                    ),
            )
        }
    }
}
