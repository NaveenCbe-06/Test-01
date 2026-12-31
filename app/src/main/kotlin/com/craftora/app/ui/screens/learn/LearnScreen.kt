package com.craftora.app.ui.screens.learn

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.craftora.app.data.model.ArtisanStory
import com.craftora.app.data.model.CraftLesson
import com.craftora.app.data.model.CraftTopic
import com.craftora.app.data.model.QuizQuestion
import com.craftora.app.ui.components.CraftoraBannerCard
import com.craftora.app.ui.components.CraftoraCard
import com.craftora.app.ui.components.CraftoraElevatedCard
import com.craftora.app.ui.components.CraftoraIcons
import com.craftora.app.ui.components.CraftoraOutlinedButton
import com.craftora.app.ui.components.CraftoraPrimaryButton
import com.craftora.app.ui.components.CraftoraTextButton
import com.craftora.app.ui.theme.CraftoraTheme
import com.craftora.app.ui.theme.CraftoraThemeTokens

@Composable
fun LearnScreen(
    modifier: Modifier = Modifier,
    onOpenLessonDetail: ((String) -> Unit)? = null,
    viewModel: LearnViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    LearnScreenContent(
        uiState = uiState,
        onTopicSelected = viewModel::onTopicSelected,
        onOpenLesson = { lesson ->
            if (onOpenLessonDetail != null) {
                onOpenLessonDetail(lesson.id)
            } else {
                viewModel.onOpenLesson(lesson)
            }
        },
        onDismissLesson = viewModel::onDismissLesson,
        onToggleLessonCompleted = viewModel::onToggleLessonCompleted,
        onOpenStory = viewModel::onOpenStory,
        onDismissStory = viewModel::onDismissStory,
        onStartQuiz = viewModel::onStartQuiz,
        onSelectQuizOption = viewModel::onSelectQuizOption,
        onNextQuizQuestion = viewModel::onNextQuizQuestion,
        onDismissQuiz = viewModel::onDismissQuiz,
        modifier = modifier
    )
}

/**
 * Learning Center with:
 * - Compact progress bar (real completion count only)
 * - Compact Knowledge Quiz trigger
 * - Compact Artisan Stories row
 * - One Topics filter row
 * - Clean Lesson Cards as the primary focus
 */
@Composable
internal fun LearnScreenContent(
    uiState: LearnUiState,
    onTopicSelected: (CraftTopic) -> Unit,
    onOpenLesson: (CraftLesson) -> Unit,
    onDismissLesson: () -> Unit,
    onToggleLessonCompleted: (String) -> Unit,
    onOpenStory: (ArtisanStory) -> Unit,
    onDismissStory: () -> Unit,
    onStartQuiz: () -> Unit,
    onSelectQuizOption: (Int) -> Unit,
    onNextQuizQuestion: () -> Unit,
    onDismissQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                top = spacing.screenVertical,
                bottom = spacing.xxl
            ),
            verticalArrangement = Arrangement.spacedBy(spacing.lg)
        ) {
            // Heading
            item {
                Column(
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal),
                    verticalArrangement = Arrangement.spacedBy(spacing.xs)
                ) {
                    Text(
                        text = "Learning Center",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Build lasting knowledge of India's craft techniques and heritage.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Compact Progress Card
            item {
                CompactProgressCard(
                    completed = uiState.completedCount,
                    total = uiState.allLessons.size,
                    progress = uiState.progressFraction,
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                )
            }

            // Compact Knowledge Quiz Card
            item {
                CompactQuizBanner(
                    questionCount = uiState.quizQuestions.size,
                    onStartQuiz = onStartQuiz,
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                )
            }

            // Artisan Stories (compact horizontal row)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    Text(
                        text = "Artisan Stories",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = spacing.screenHorizontal),
                        horizontalArrangement = Arrangement.spacedBy(spacing.md)
                    ) {
                        items(items = uiState.stories, key = { it.id }) { story ->
                            CompactArtisanStoryCard(
                                story = story,
                                onClick = { onOpenStory(story) }
                            )
                        }
                    }
                }
            }

            // One Topics Row
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    Text(
                        text = "Lessons",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = spacing.screenHorizontal),
                        horizontalArrangement = Arrangement.spacedBy(spacing.sm)
                    ) {
                        items(items = CraftTopic.entries, key = { it.name }) { topic ->
                            val selected = uiState.selectedTopic == topic
                            FilterChip(
                                selected = selected,
                                onClick = { onTopicSelected(topic) },
                                label = {
                                    Text(
                                        text = topic.label,
                                        style = MaterialTheme.typography.labelMedium,
                                        maxLines = 1
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = CraftoraThemeTokens.colors.cardBorder,
                                    selectedBorderColor = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                    }
                }
            }

            // Clean Lesson Cards (Main Focus)
            items(items = uiState.filteredLessons, key = { it.id }) { lesson ->
                val isCompleted = uiState.completedLessonIds.contains(lesson.id)
                CleanLessonCard(
                    lesson = lesson,
                    isCompleted = isCompleted,
                    onClick = { onOpenLesson(lesson) },
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                )
            }
        }

        // Lesson Reader Dialog
        uiState.activeLesson?.let { lesson ->
            val isCompleted = uiState.completedLessonIds.contains(lesson.id)
            LessonReaderDialog(
                lesson = lesson,
                isCompleted = isCompleted,
                onToggleCompleted = { onToggleLessonCompleted(lesson.id) },
                onDismiss = onDismissLesson
            )
        }

        // Artisan Story Reader Dialog
        uiState.activeStory?.let { story ->
            AlertDialog(
                onDismissRequest = onDismissStory,
                containerColor = MaterialTheme.colorScheme.surface,
                titleContentColor = MaterialTheme.colorScheme.onSurface,
                textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                title = {
                    Text(
                        text = story.title,
                        style = MaterialTheme.typography.headlineSmall
                    )
                },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(spacing.sm),
                        modifier = Modifier.verticalScroll(rememberScrollState())
                    ) {
                        Text(
                            text = "${story.community} • ${story.state}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = story.storyBody,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                },
                confirmButton = {
                    CraftoraTextButton(text = "Close", onClick = onDismissStory)
                }
            )
        }

        // Interactive Knowledge Quiz Dialog
        if (uiState.quizSession.isOpen) {
            KnowledgeQuizDialog(
                questions = uiState.quizQuestions,
                session = uiState.quizSession,
                onSelectOption = onSelectQuizOption,
                onNext = onNextQuizQuestion,
                onRetry = onStartQuiz,
                onDismiss = onDismissQuiz
            )
        }
    }
}

@Composable
private fun CompactProgressCard(
    completed: Int,
    total: Int,
    progress: Float,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraCard(
        contentPadding = spacing.cardPaddingCompact,
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Your Progress",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "$completed of $total lessons",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.secondary
            )
        }
        Spacer(modifier = Modifier.height(spacing.sm))
        LinearProgressIndicator(
            progress = { progress },
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant,
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
        )
    }
}

@Composable
private fun CompactQuizBanner(
    questionCount: Int,
    onStartQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraBannerCard(
        onClick = onStartQuiz,
        contentPadding = spacing.cardPaddingCompact,
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(spacing.md)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = CraftoraIcons.Quiz,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(spacing.iconMedium)
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(spacing.xxs)
            ) {
                Text(
                    text = "Knowledge Quiz",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "$questionCount quick questions on Indian crafts",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = CraftoraIcons.ChevronRight,
                contentDescription = "Start quiz",
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(spacing.iconMedium)
            )
        }
    }
}

@Composable
private fun CompactArtisanStoryCard(
    story: ArtisanStory,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraElevatedCard(
        onClick = onClick,
        contentPadding = spacing.cardPaddingCompact,
        modifier = modifier.width(216.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 104.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(spacing.xxs)) {
                Text(
                    text = story.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = story.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                text = "${story.community} • ${story.state}",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun CleanLessonCard(
    lesson: CraftLesson,
    isCompleted: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraCard(
        onClick = onClick,
        contentPadding = 0.dp,
        modifier = modifier
    ) {
        Image(
            painter = painterResource(id = lesson.imageRes),
            contentDescription = lesson.imageContentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
        )
        Column(modifier = Modifier.padding(spacing.lg)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .clip(RoundedCornerShape(6.dp))
                        .background(CraftoraThemeTokens.colors.badgeBackground)
                        .padding(horizontal = spacing.sm, vertical = spacing.xxs)
                ) {
                    Text(
                        text = "${lesson.topic.label} • ${lesson.difficulty.label}".uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = CraftoraThemeTokens.colors.badgeContent,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.width(spacing.sm))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(spacing.xs)
                ) {
                    if (isCompleted) {
                        Icon(
                            imageVector = CraftoraIcons.Success,
                            contentDescription = "Completed",
                            tint = CraftoraThemeTokens.colors.success,
                            modifier = Modifier.size(spacing.iconSmall)
                        )
                    }
                    Text(
                        text = if (isCompleted) "Completed" else lesson.readTimeLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isCompleted) {
                            CraftoraThemeTokens.colors.success
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        maxLines = 1
                    )
                }
            }
            Spacer(modifier = Modifier.height(spacing.sm))
            Text(
                text = lesson.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(spacing.xs))
            Text(
                text = lesson.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun LessonReaderDialog(
    lesson: CraftLesson,
    isCompleted: Boolean,
    onToggleCompleted: () -> Unit,
    onDismiss: () -> Unit
) {
    val spacing = CraftoraThemeTokens.spacing
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        titleContentColor = MaterialTheme.colorScheme.onSurface,
        textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        title = {
            Text(
                text = lesson.title,
                style = MaterialTheme.typography.headlineSmall
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(spacing.sm),
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = "${lesson.topic.label} • ${lesson.readTimeLabel}",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
                lesson.bodyParagraphs.forEach { paragraph ->
                    Text(
                        text = paragraph,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                HorizontalDivider(color = CraftoraThemeTokens.colors.divider)
                Text(
                    text = "Key takeaway: ${lesson.keyTakeaway}",
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        },
        confirmButton = {
            CraftoraPrimaryButton(
                text = if (isCompleted) "Completed" else "Mark Complete",
                leadingIcon = if (isCompleted) CraftoraIcons.Success else null,
                onClick = onToggleCompleted
            )
        },
        dismissButton = {
            CraftoraTextButton(text = "Close", onClick = onDismiss)
        }
    )
}

@Composable
private fun KnowledgeQuizDialog(
    questions: List<QuizQuestion>,
    session: QuizSessionState,
    onSelectOption: (Int) -> Unit,
    onNext: () -> Unit,
    onRetry: () -> Unit,
    onDismiss: () -> Unit
) {
    val spacing = CraftoraThemeTokens.spacing

    if (session.isFinished) {
        AlertDialog(
            onDismissRequest = onDismiss,
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface,
            textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
            title = {
                Text(
                    text = "Quiz Results",
                    style = MaterialTheme.typography.headlineSmall
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.md)) {
                    Text(
                        text = "${session.score} / ${questions.size} (${session.accuracyPercent}%)",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Your actual score has been saved to your Craftora profile.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(spacing.xs)
                    ) {
                        session.answerResults.forEachIndexed { idx, correct ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(
                                        if (correct) {
                                            CraftoraThemeTokens.colors.success.copy(alpha = 0.25f)
                                        } else {
                                            MaterialTheme.colorScheme.error.copy(alpha = 0.22f)
                                        }
                                    )
                                    .padding(vertical = spacing.xs),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${idx + 1}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (correct) {
                                        CraftoraThemeTokens.colors.success
                                    } else {
                                        MaterialTheme.colorScheme.error
                                    }
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                CraftoraPrimaryButton(text = "Retry", onClick = onRetry)
            },
            dismissButton = {
                CraftoraTextButton(text = "Done", onClick = onDismiss)
            }
        )
        return
    }

    val question = questions.getOrNull(session.questionIndex) ?: return
    val answered = session.selectedOptionIndex != null

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        titleContentColor = MaterialTheme.colorScheme.onSurface,
        textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        title = {
            Text(
                text = "Question ${session.questionIndex + 1} of ${questions.size}",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(spacing.sm),
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = question.prompt,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                question.options.forEachIndexed { idx, option ->
                    val isSelected = session.selectedOptionIndex == idx
                    val isCorrect = idx == question.correctIndex
                    val bgColor = when {
                        answered && isCorrect -> CraftoraThemeTokens.colors.success.copy(alpha = 0.22f)
                        answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.error.copy(alpha = 0.2f)
                        else -> MaterialTheme.colorScheme.surfaceVariant
                    }
                    val borderColor = when {
                        answered && isCorrect -> CraftoraThemeTokens.colors.success
                        answered && isSelected && !isCorrect -> MaterialTheme.colorScheme.error
                        else -> CraftoraThemeTokens.colors.cardBorder
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.small)
                            .background(bgColor)
                            .border(1.dp, borderColor, MaterialTheme.shapes.small)
                            .clickable(enabled = !answered) { onSelectOption(idx) }
                            .padding(horizontal = spacing.md, vertical = spacing.sm + 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(spacing.sm)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(22.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.surface),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = ('A' + idx).toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Text(
                            text = option,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                if (answered) {
                    val wasCorrect = session.selectedOptionIndex == question.correctIndex
                    Text(
                        text = if (wasCorrect) "Correct!" else "Not quite — correct answer highlighted.",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (wasCorrect) {
                            CraftoraThemeTokens.colors.success
                        } else {
                            MaterialTheme.colorScheme.error
                        }
                    )
                    Text(
                        text = question.explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                } else if (session.validationHint != null) {
                    Text(
                        text = session.validationHint,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            if (answered) {
                CraftoraPrimaryButton(
                    text = if (session.questionIndex == questions.lastIndex) "See Score" else "Next",
                    onClick = onNext
                )
            } else {
                CraftoraOutlinedButton(
                    text = "Close",
                    onClick = onDismiss
                )
            }
        },
        dismissButton = if (answered) {
            {
                CraftoraTextButton(text = "Close", onClick = onDismiss)
            }
        } else {
            null
        }
    )
}

@Preview(showBackground = true)
@Composable
private fun LearnScreenDarkPreview() {
    CraftoraTheme(darkTheme = true) {
        LearnScreenContent(
            uiState = LearnUiState(),
            onTopicSelected = {},
            onOpenLesson = {},
            onDismissLesson = {},
            onToggleLessonCompleted = {},
            onOpenStory = {},
            onDismissStory = {},
            onStartQuiz = {},
            onSelectQuizOption = {},
            onNextQuizQuestion = {},
            onDismissQuiz = {}
        )
    }
}
