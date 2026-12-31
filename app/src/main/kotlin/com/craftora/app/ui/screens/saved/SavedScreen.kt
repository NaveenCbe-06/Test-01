package com.craftora.app.ui.screens.saved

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.craftora.app.data.model.CraftDetail
import com.craftora.app.data.repository.CraftCatalog
import com.craftora.app.ui.components.CraftoraCard
import com.craftora.app.ui.components.CraftoraElevatedCard
import com.craftora.app.ui.components.CraftoraIconButton
import com.craftora.app.ui.components.CraftoraIcons
import com.craftora.app.ui.components.CraftoraOutlinedCard
import com.craftora.app.ui.theme.CraftoraTheme
import com.craftora.app.ui.theme.CraftoraThemeTokens

@Composable
fun SavedScreen(
    modifier: Modifier = Modifier,
    onOpenCraft: (String) -> Unit = {},
    viewModel: SavedViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    SavedScreenContent(
        uiState = uiState,
        onOpenCraft = onOpenCraft,
        onToggleBookmark = { craftId ->
            val alreadySaved = uiState.savedCrafts.any { it.id == craftId }
            if (alreadySaved) {
                viewModel.onRemoveBookmark(craftId)
            } else {
                viewModel.onToggleBookmark(craftId)
            }
        },
        modifier = modifier
    )
}

/**
 * Saved Crafts screen with strictly separated sections:
 * 1. Saved Crafts (bookmarked items only, or clean empty state)
 * 2. Recommended to Explore (clearly marked as NOT saved yet)
 */
@Composable
internal fun SavedScreenContent(
    uiState: SavedUiState,
    onOpenCraft: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(spacing.lg)
        ) {
            // Heading
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.xs)) {
                    Text(
                        text = "Saved Crafts",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (uiState.savedCrafts.isEmpty()) {
                            "0 crafts bookmarked"
                        } else {
                            "${uiState.savedCrafts.size} ${if (uiState.savedCrafts.size == 1) "craft" else "crafts"} bookmarked"
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Saved items OR clean empty state
            if (uiState.savedCrafts.isEmpty()) {
                item {
                    CleanEmptySavedCard()
                }
            } else {
                items(
                    items = uiState.savedCrafts,
                    key = { "saved-${it.id}" }
                ) { craft ->
                    SavedCraftRowCard(
                        craft = craft,
                        isSaved = true,
                        onOpen = { onOpenCraft(craft.id) },
                        onToggleBookmark = { onToggleBookmark(craft.id) }
                    )
                }
            }

            // Clearly separated Recommendations section (never shown as saved items)
            if (uiState.recommendedCrafts.isNotEmpty()) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(spacing.xs)) {
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = spacing.sm),
                            color = CraftoraThemeTokens.colors.divider
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Recommended to Explore",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(spacing.sm))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                                    .padding(horizontal = spacing.sm, vertical = spacing.xxs)
                            ) {
                                Text(
                                    text = "Not saved",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                            }
                        }
                        Text(
                            text = "Suggestions below are not in your saved list until you bookmark them.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                items(
                    items = uiState.recommendedCrafts,
                    key = { "rec-${it.id}" }
                ) { craft ->
                    SavedCraftRowCard(
                        craft = craft,
                        isSaved = false,
                        onOpen = { onOpenCraft(craft.id) },
                        onToggleBookmark = { onToggleBookmark(craft.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun CleanEmptySavedCard(
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraOutlinedCard(
        contentPadding = spacing.xxl,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(spacing.sm)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = CraftoraIcons.SavedOutlined,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(spacing.iconLarge)
                )
            }
            Text(
                text = "No saved crafts yet",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Tap the bookmark icon on any craft card or detail page to keep it here.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun SavedCraftRowCard(
    craft: CraftDetail,
    isSaved: Boolean,
    onOpen: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    val content: @Composable () -> Unit = {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(spacing.md)
        ) {
            Image(
                painter = painterResource(id = craft.imageRes),
                contentDescription = craft.imageContentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .width(88.dp)
                    .aspectRatio(4f / 3f)
                    .clip(MaterialTheme.shapes.small)
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(spacing.xxs)
            ) {
                Text(
                    text = craft.category.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.secondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = craft.name,
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${craft.region}, ${craft.state}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            CraftoraIconButton(
                icon = if (isSaved) CraftoraIcons.Saved else CraftoraIcons.SavedOutlined,
                contentDescription = if (isSaved) {
                    "Remove ${craft.name} from saved"
                } else {
                    "Bookmark ${craft.name}"
                },
                onClick = onToggleBookmark
            )
        }
    }

    if (isSaved) {
        CraftoraElevatedCard(
            onClick = onOpen,
            contentPadding = spacing.cardPaddingCompact,
            modifier = modifier
        ) {
            content()
        }
    } else {
        CraftoraCard(
            onClick = onOpen,
            contentPadding = spacing.cardPaddingCompact,
            modifier = modifier
        ) {
            content()
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SavedScreenEmptyDarkPreview() {
    CraftoraTheme(darkTheme = true) {
        SavedScreenContent(
            uiState = SavedUiState(
                savedCrafts = emptyList(),
                recommendedCrafts = CraftCatalog.allCrafts.take(3)
            ),
            onOpenCraft = {},
            onToggleBookmark = {}
        )
    }
}
