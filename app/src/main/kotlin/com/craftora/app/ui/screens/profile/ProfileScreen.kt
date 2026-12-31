package com.craftora.app.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.craftora.app.ui.components.CraftoraBannerCard
import com.craftora.app.ui.components.CraftoraCard
import com.craftora.app.ui.components.CraftoraIcons
import com.craftora.app.ui.components.CraftoraOutlinedButton
import com.craftora.app.ui.components.CraftoraOutlinedCard
import com.craftora.app.ui.components.CraftoraPrimaryButton
import com.craftora.app.ui.components.CraftoraTextButton
import com.craftora.app.ui.theme.CraftoraTheme
import com.craftora.app.ui.theme.CraftoraThemeTokens

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ProfileScreenContent(
        uiState = uiState,
        onDarkThemeToggle = viewModel::onDarkThemeToggle,
        onOpenEditProfile = viewModel::onOpenEditProfile,
        onDismissEditProfile = viewModel::onDismissEditProfile,
        onSaveProfile = viewModel::onSaveProfile,
        onOpenAbout = viewModel::onOpenAbout,
        onDismissAbout = viewModel::onDismissAbout,
        modifier = modifier
    )
}

/**
 * Craftora Profile screen containing cleanly organized sections:
 * 1. Profile Information
 * 2. Learning Statistics (real live counts only)
 * 3. Completed Lessons
 * 4. Achievements (unlocked solely from real progress)
 * 5. Settings (live dark/light theme switch & About)
 */
@Composable
internal fun ProfileScreenContent(
    uiState: ProfileUiState,
    onDarkThemeToggle: (Boolean) -> Unit,
    onOpenEditProfile: () -> Unit,
    onDismissEditProfile: () -> Unit,
    onSaveProfile: (String, String) -> Unit,
    onOpenAbout: () -> Unit,
    onDismissAbout: () -> Unit,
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
                start = spacing.screenHorizontal,
                end = spacing.screenHorizontal,
                top = spacing.screenVertical,
                bottom = spacing.xxl
            ),
            verticalArrangement = Arrangement.spacedBy(spacing.xl)
        ) {
            // Heading
            item {
                Text(
                    text = "Profile",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // 1. Profile Information
            item {
                CraftoraBannerCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(spacing.md)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = CraftoraIcons.Profile,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(spacing.iconHero - 4.dp)
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(spacing.xxs)
                        ) {
                            Text(
                                text = uiState.displayName,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = uiState.learnerBio,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(spacing.md))
                    CraftoraOutlinedButton(
                        text = "Edit Profile",
                        onClick = onOpenEditProfile,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // 2. Learning Statistics
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    ProfileSectionTitle("Learning Statistics")
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(spacing.sm)
                    ) {
                        StatTile(
                            label = "Lessons",
                            value = "${uiState.completedLessons.size}/${uiState.totalLessonCount}",
                            modifier = Modifier.weight(1f)
                        )
                        StatTile(
                            label = "Saved",
                            value = uiState.savedCraftsCount.toString(),
                            modifier = Modifier.weight(1f)
                        )
                        StatTile(
                            label = "Quizzes",
                            value = uiState.quizzesCompletedCount.toString(),
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (uiState.bestQuizTotal > 0) {
                        Text(
                            text = "Best quiz score: ${uiState.bestQuizScore} of ${uiState.bestQuizTotal}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            }

            // 3. Completed Lessons
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    ProfileSectionTitle("Completed Lessons")
                    if (uiState.completedLessons.isEmpty()) {
                        CraftoraOutlinedCard {
                            Text(
                                text = "No completed lessons yet. Finish a lesson in Learn to see it listed here.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        CraftoraCard {
                            uiState.completedLessons.forEachIndexed { idx, lesson ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(spacing.md),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = spacing.xs)
                                ) {
                                    Icon(
                                        imageVector = CraftoraIcons.Success,
                                        contentDescription = "Completed",
                                        tint = CraftoraThemeTokens.colors.success,
                                        modifier = Modifier.size(spacing.iconMedium)
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = lesson.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = lesson.topic.label,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                if (idx < uiState.completedLessons.lastIndex) {
                                    HorizontalDivider(
                                        modifier = Modifier.padding(vertical = spacing.xs),
                                        color = CraftoraThemeTokens.colors.divider
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 4. Achievements
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    ProfileSectionTitle("Achievements")
                    CraftoraCard {
                        uiState.achievements.forEachIndexed { idx, achievement ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(spacing.md),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = spacing.xs)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(
                                            if (achievement.isUnlocked) {
                                                MaterialTheme.colorScheme.primary
                                            } else {
                                                MaterialTheme.colorScheme.surfaceVariant
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = CraftoraIcons.Star,
                                        contentDescription = null,
                                        tint = if (achievement.isUnlocked) {
                                            MaterialTheme.colorScheme.onPrimary
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                                        },
                                        modifier = Modifier.size(spacing.iconMedium)
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = achievement.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = achievement.requirement,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Spacer(modifier = Modifier.width(spacing.sm))
                                Text(
                                    text = if (achievement.isUnlocked) "Unlocked" else "Locked",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (achievement.isUnlocked) {
                                        CraftoraThemeTokens.colors.success
                                    } else {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    },
                                    maxLines = 1
                                )
                            }
                            if (idx < uiState.achievements.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = spacing.xs),
                                    color = CraftoraThemeTokens.colors.divider
                                )
                            }
                        }
                    }
                }
            }

            // 5. Settings
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    ProfileSectionTitle("Settings")
                    CraftoraCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(spacing.md)
                        ) {
                            Icon(
                                imageVector = if (uiState.darkThemeEnabled) {
                                    CraftoraIcons.DarkMode
                                } else {
                                    CraftoraIcons.LightMode
                                },
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(spacing.iconMedium)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Dark Theme",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = if (uiState.darkThemeEnabled) "Earthy dark palette" else "Warm light palette",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = uiState.darkThemeEnabled,
                                onCheckedChange = onDarkThemeToggle,
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                                    checkedTrackColor = MaterialTheme.colorScheme.primary
                                )
                            )
                        }
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = spacing.sm),
                            color = CraftoraThemeTokens.colors.divider
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(MaterialTheme.shapes.small)
                                .clickable { onOpenAbout() }
                                .padding(vertical = spacing.xs),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(spacing.md)
                        ) {
                            Icon(
                                imageVector = CraftoraIcons.Info,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(spacing.iconMedium)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "About Craftora",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "Version 1.0.0 • Credits & licenses",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(
                                imageVector = CraftoraIcons.ChevronRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(spacing.iconMedium)
                            )
                        }
                    }
                }
            }
        }

        if (uiState.showEditProfileDialog) {
            EditProfileDialog(
                initialName = uiState.displayName,
                initialBio = uiState.learnerBio,
                onSave = onSaveProfile,
                onDismiss = onDismissEditProfile
            )
        }

        if (uiState.showAboutDialog) {
            AlertDialog(
                onDismissRequest = onDismissAbout,
                containerColor = MaterialTheme.colorScheme.surface,
                titleContentColor = MaterialTheme.colorScheme.onSurface,
                textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                title = {
                    Text(text = "About Craftora", style = MaterialTheme.typography.headlineSmall)
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                        Text(
                            text = "Craftora v1.0.0 (com.craftora.app)",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = "100% offline-ready: all crafts, map boundaries, lessons, quizzes, saved items, preferences, and verified craft photographs are stored locally on your device.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Map boundaries derived from curated India state GeoJSON data (udit-001/india-maps-data). Craft photographs are CC-licensed Wikimedia Commons works with attribution shown on each craft and lesson page.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                },
                confirmButton = {
                    CraftoraTextButton(text = "Close", onClick = onDismissAbout)
                }
            )
        }
    }
}

@Composable
private fun ProfileSectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onBackground,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
    )
}

@Composable
private fun StatTile(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraCard(
        contentPadding = spacing.cardPaddingCompact,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(spacing.xxs)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun EditProfileDialog(
    initialName: String,
    initialBio: String,
    onSave: (String, String) -> Unit,
    onDismiss: () -> Unit
) {
    var name by remember(initialName) { mutableStateOf(initialName) }
    var bio by remember(initialBio) { mutableStateOf(initialBio) }
    val spacing = CraftoraThemeTokens.spacing

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        titleContentColor = MaterialTheme.colorScheme.onSurface,
        title = {
            Text(text = "Edit Profile", style = MaterialTheme.typography.headlineSmall)
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(spacing.md)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    singleLine = true,
                    label = { Text("Display Name") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = bio,
                    onValueChange = { bio = it },
                    maxLines = 2,
                    label = { Text("Short Bio") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            CraftoraPrimaryButton(
                text = "Save",
                enabled = name.trim().isNotEmpty(),
                onClick = { onSave(name, bio) }
            )
        },
        dismissButton = {
            CraftoraTextButton(text = "Cancel", onClick = onDismiss)
        }
    )
}

@Preview(showBackground = true)
@Composable
private fun ProfileScreenDarkPreview() {
    CraftoraTheme(darkTheme = true) {
        ProfileScreenContent(
            uiState = ProfileUiState(
                achievements = listOf(
                    AchievementItem("a1", "First Lesson", "Complete 1 lesson in Learn", false),
                    AchievementItem("a2", "Craft Curator", "Bookmark 1 craft to Saved", true)
                )
            ),
            onDarkThemeToggle = {},
            onOpenEditProfile = {},
            onDismissEditProfile = {},
            onSaveProfile = { _, _ -> },
            onOpenAbout = {},
            onDismissAbout = {}
        )
    }
}
