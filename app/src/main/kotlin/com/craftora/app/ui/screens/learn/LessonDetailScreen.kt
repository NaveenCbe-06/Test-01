package com.craftora.app.ui.screens.learn

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.craftora.app.data.repository.InMemoryLearningProgressRepository
import com.craftora.app.data.repository.LearnCatalog
import com.craftora.app.data.repository.LearningProgressRepository
import com.craftora.app.ui.components.CraftoraBannerCard
import com.craftora.app.ui.components.CraftoraCard
import com.craftora.app.ui.components.CraftoraIconButton
import com.craftora.app.ui.components.CraftoraIcons
import com.craftora.app.ui.components.CraftoraOutlinedButton
import com.craftora.app.ui.components.CraftoraPrimaryButton
import com.craftora.app.ui.theme.CraftoraThemeTokens

/**
 * Full-screen lesson reader with difficulty, reading time, Room-backed completion
 * tracking, and Previous/Next lesson navigation.
 */
@Composable
fun LessonDetailScreen(
    lessonId: String,
    onBack: () -> Unit,
    onNavigateLesson: (String) -> Unit,
    modifier: Modifier = Modifier,
    progressRepository: LearningProgressRepository = InMemoryLearningProgressRepository,
    viewModel: LessonDetailViewModel = viewModel(key = lessonId) {
        LessonDetailViewModel(lessonId = lessonId, progressRepository = progressRepository)
    }
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lesson = uiState.lesson
    val spacing = CraftoraThemeTokens.spacing

    if (lesson == null) {
        Surface(
            modifier = modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(spacing.xxl),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(spacing.md)
                ) {
                    Text(
                        text = "Lesson not found.",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    CraftoraIconButton(
                        icon = CraftoraIcons.Back,
                        contentDescription = "Go back",
                        onClick = onBack
                    )
                }
            }
        }
        return
    }

    val isCompleted = uiState.isCompleted
    val lessonNumber = uiState.lessonNumber
    val totalLessons = uiState.totalLessons
    val previousLessonId = uiState.previousLessonId
    val nextLessonId = uiState.nextLessonId

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding(),
            contentPadding = PaddingValues(
                horizontal = spacing.screenHorizontal,
                vertical = spacing.screenVertical
            ),
            verticalArrangement = Arrangement.spacedBy(spacing.lg)
        ) {
            // Top bar with Back and lesson index
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(spacing.md)
                ) {
                    CraftoraIconButton(
                        icon = CraftoraIcons.Back,
                        contentDescription = "Back to Learn",
                        onClick = onBack
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Lesson $lessonNumber of $totalLessons",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "${lesson.topic.label} • ${lesson.difficulty.label} • ${lesson.readTimeLabel}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            // Title & meta banner with genuine verified craft photograph
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.xs)) {
                    CraftoraBannerCard(contentPadding = 0.dp) {
                        Image(
                            painter = painterResource(id = lesson.imageRes),
                            contentDescription = lesson.imageContentDescription,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                        )
                        Column(modifier = Modifier.padding(spacing.xl)) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(spacing.sm),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                MetaPill(label = lesson.difficulty.label.uppercase())
                                MetaPill(label = lesson.readTimeLabel)
                            }
                            Spacer(modifier = Modifier.height(spacing.md))
                            Text(
                                text = lesson.title,
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(modifier = Modifier.height(spacing.xs))
                            Text(
                                text = lesson.summary,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Text(
                        text = lesson.photoCredit,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Full lesson paragraphs
            item {
                CraftoraCard {
                    Column(verticalArrangement = Arrangement.spacedBy(spacing.md)) {
                        lesson.bodyParagraphs.forEach { paragraph ->
                            Text(
                                text = paragraph,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        HorizontalDivider(color = CraftoraThemeTokens.colors.divider)
                        Column(verticalArrangement = Arrangement.spacedBy(spacing.xxs)) {
                            Text(
                                text = "KEY TAKEAWAY",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = lesson.keyTakeaway,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                }
            }

            // Persistent completion button
            item {
                CraftoraPrimaryButton(
                    text = if (isCompleted) "Completed (Tap to Undo)" else "Mark Lesson Complete",
                    leadingIcon = if (isCompleted) CraftoraIcons.Success else null,
                    onClick = viewModel::onToggleCompleted,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Previous / Next lesson navigation
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(spacing.sm)
                ) {
                    if (previousLessonId != null) {
                        CraftoraOutlinedButton(
                            text = "Previous",
                            leadingIcon = CraftoraIcons.Back,
                            onClick = { onNavigateLesson(previousLessonId) },
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }

                    if (nextLessonId != null) {
                        CraftoraOutlinedButton(
                            text = "Next",
                            leadingIcon = CraftoraIcons.Forward,
                            onClick = { onNavigateLesson(nextLessonId) },
                            modifier = Modifier.weight(1f)
                        )
                    } else {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun MetaPill(label: String) {
    val spacing = CraftoraThemeTokens.spacing
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(CraftoraThemeTokens.colors.badgeBackground)
            .padding(horizontal = spacing.sm, vertical = spacing.xxs)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = CraftoraThemeTokens.colors.badgeContent,
            maxLines = 1
        )
    }
}
