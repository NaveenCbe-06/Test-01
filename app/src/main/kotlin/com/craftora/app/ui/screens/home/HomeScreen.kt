package com.craftora.app.ui.screens.home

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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import com.craftora.app.data.model.AppOverview
import com.craftora.app.data.model.HomeCraftItem
import com.craftora.app.data.model.HomeFeed
import com.craftora.app.data.model.LearningHighlight
import com.craftora.app.data.repository.DefaultCraftoraRepository
import com.craftora.app.ui.components.CraftoraBannerCard
import com.craftora.app.ui.components.CraftoraBrandMark
import com.craftora.app.ui.components.CraftoraCard
import com.craftora.app.ui.components.CraftoraElevatedCard
import com.craftora.app.ui.components.CraftoraIconButton
import com.craftora.app.ui.components.CraftoraIcons
import com.craftora.app.ui.components.CraftoraPrimaryButton
import com.craftora.app.ui.components.CraftoraTextButton
import com.craftora.app.ui.theme.CraftoraTheme
import com.craftora.app.ui.theme.CraftoraThemeTokens

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onOpenLearn: () -> Unit = {},
    onOpenCraft: ((String) -> Unit)? = null,
    viewModel: HomeViewModel = viewModel { HomeViewModel(DefaultCraftoraRepository()) }
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreenContent(
        uiState = uiState,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onClearSearch = viewModel::onClearSearch,
        onSelectCraft = { item ->
            if (onOpenCraft != null) {
                onOpenCraft(item.id)
            } else {
                viewModel.onSelectCraft(item)
            }
        },
        onDismissCraftDialog = viewModel::onDismissCraftDialog,
        onOpenNotifications = viewModel::onOpenNotifications,
        onDismissNotifications = viewModel::onDismissNotifications,
        onOpenLearn = onOpenLearn,
        modifier = modifier
    )
}

/**
 * Craftora Home screen containing strictly:
 * 1. Branding  2. Notification  3. Namaste Greeting  4. Search
 * 5. Craft of the Day  6. Popular Crafts  7. Continue Learning
 */
@Composable
internal fun HomeScreenContent(
    uiState: HomeUiState,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onSelectCraft: (HomeCraftItem) -> Unit,
    onDismissCraftDialog: () -> Unit,
    onOpenNotifications: () -> Unit,
    onDismissNotifications: () -> Unit,
    onOpenLearn: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        when (uiState) {
            HomeUiState.Loading -> Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }

            is HomeUiState.Error -> Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = spacing.xxl),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = uiState.message,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.error,
                    textAlign = TextAlign.Center
                )
            }

            is HomeUiState.Success -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(
                        top = spacing.screenVertical,
                        bottom = spacing.xxl
                    ),
                    verticalArrangement = Arrangement.spacedBy(spacing.xl)
                ) {
                    // 1. Branding & 2. Notification
                    item {
                        HomeHeaderRow(
                            appName = uiState.feed.overview.appName,
                            onNotificationsClick = onOpenNotifications,
                            modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                        )
                    }

                    // 3. Namaste Greeting
                    item {
                        NamasteGreetingSection(
                            greeting = uiState.feed.greeting,
                            subtitle = uiState.feed.overview.tagline,
                            modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                        )
                    }

                    // 4. Search
                    item {
                        HomeSearchBar(
                            query = uiState.searchQuery,
                            onQueryChange = onSearchQueryChange,
                            onClear = onClearSearch,
                            modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                        )
                    }

                    // 5. Craft of the Day
                    if (uiState.craftOfTheDayMatchesSearch) {
                        item {
                            Column(
                                modifier = Modifier.padding(horizontal = spacing.screenHorizontal),
                                verticalArrangement = Arrangement.spacedBy(spacing.md)
                            ) {
                                SectionHeading(title = "Craft of the Day")
                                CraftOfTheDayCard(
                                    craft = uiState.feed.craftOfTheDay,
                                    onClick = { onSelectCraft(uiState.feed.craftOfTheDay) }
                                )
                            }
                        }
                    }

                    // 6. Popular Crafts
                    item {
                        Column(
                            verticalArrangement = Arrangement.spacedBy(spacing.md)
                        ) {
                            SectionHeading(
                                title = "Popular Crafts",
                                modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                            )
                            if (uiState.filteredPopularCrafts.isEmpty()) {
                                CraftoraCard(
                                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                                ) {
                                    Text(
                                        text = "No matching crafts found for \"${uiState.searchQuery.trim()}\".",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            } else {
                                LazyRow(
                                    contentPadding = PaddingValues(horizontal = spacing.screenHorizontal),
                                    horizontalArrangement = Arrangement.spacedBy(spacing.md)
                                ) {
                                    items(
                                        items = uiState.filteredPopularCrafts,
                                        key = { it.id }
                                    ) { craft ->
                                        PopularCraftCard(
                                            craft = craft,
                                            onClick = { onSelectCraft(craft) }
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // 7. Continue Learning
                    item {
                        Column(
                            modifier = Modifier.padding(horizontal = spacing.screenHorizontal),
                            verticalArrangement = Arrangement.spacedBy(spacing.md)
                        ) {
                            SectionHeading(title = "Continue Learning")
                            ContinueLearningCard(
                                highlight = uiState.feed.continueLearning,
                                onOpenLearn = onOpenLearn
                            )
                        }
                    }
                }

                // Interactive craft preview dialog
                uiState.selectedCraft?.let { craft ->
                    AlertDialog(
                        onDismissRequest = onDismissCraftDialog,
                        containerColor = MaterialTheme.colorScheme.surface,
                        titleContentColor = MaterialTheme.colorScheme.onSurface,
                        textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        title = {
                            Text(
                                text = craft.name,
                                style = MaterialTheme.typography.headlineSmall
                            )
                        },
                        text = {
                            Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                                Text(
                                    text = "${craft.region}, ${craft.state} • ${craft.category}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Text(
                                    text = craft.summary,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        },
                        confirmButton = {
                            CraftoraTextButton(
                                text = "Close",
                                onClick = onDismissCraftDialog
                            )
                        }
                    )
                }

                // Interactive notifications dialog
                if (uiState.showNotificationsDialog) {
                    AlertDialog(
                        onDismissRequest = onDismissNotifications,
                        containerColor = MaterialTheme.colorScheme.surface,
                        titleContentColor = MaterialTheme.colorScheme.onSurface,
                        textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        title = {
                            Text(
                                text = "Notifications",
                                style = MaterialTheme.typography.headlineSmall
                            )
                        },
                        text = {
                            Text(
                                text = "You're all caught up. New regional craft highlights will appear here.",
                                style = MaterialTheme.typography.bodyMedium
                            )
                        },
                        confirmButton = {
                            CraftoraTextButton(
                                text = "Done",
                                onClick = onDismissNotifications
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeHeaderRow(
    appName: String,
    onNotificationsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(spacing.sm),
            modifier = Modifier.weight(1f)
        ) {
            CraftoraBrandMark(size = 36.dp)
            Text(
                text = appName,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
        CraftoraIconButton(
            icon = CraftoraIcons.Notifications,
            contentDescription = "Notifications",
            onClick = onNotificationsClick
        )
    }
}

@Composable
private fun NamasteGreetingSection(
    greeting: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(CraftoraThemeTokens.spacing.xs)
    ) {
        Text(
            text = greeting,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun HomeSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onClear: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        singleLine = true,
        shape = MaterialTheme.shapes.medium,
        placeholder = {
            Text(
                text = "Search by craft, state, or material",
                style = MaterialTheme.typography.bodyMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        leadingIcon = {
            Icon(
                imageVector = CraftoraIcons.Search,
                contentDescription = null,
                modifier = Modifier.size(spacing.iconMedium)
            )
        },
        trailingIcon = if (query.isNotEmpty()) {
            {
                IconButton(onClick = onClear) {
                    Icon(
                        imageVector = CraftoraIcons.Close,
                        contentDescription = "Clear search",
                        modifier = Modifier.size(spacing.iconMedium)
                    )
                }
            }
        } else {
            null
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = CraftoraThemeTokens.colors.cardBorder,
            focusedTextColor = MaterialTheme.colorScheme.onSurface,
            unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
            focusedLeadingIconColor = MaterialTheme.colorScheme.secondary,
            unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            focusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        modifier = modifier.fillMaxWidth()
    )
}

@Composable
private fun SectionHeading(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onBackground,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier
    )
}

@Composable
private fun CraftOfTheDayCard(
    craft: HomeCraftItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraBannerCard(
        onClick = onClick,
        contentPadding = 0.dp,
        modifier = modifier
    ) {
        craft.imageRes?.let { resId ->
            Image(
                painter = painterResource(id = resId),
                contentDescription = craft.imageContentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
            )
        }
        Column(modifier = Modifier.padding(spacing.xl)) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(CraftoraThemeTokens.colors.badgeBackground)
                    .padding(horizontal = spacing.sm, vertical = spacing.xs)
            ) {
                Text(
                    text = craft.category.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = CraftoraThemeTokens.colors.badgeContent,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.height(spacing.md))
            Text(
                text = craft.name,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(spacing.xs))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(spacing.xs)
            ) {
                Icon(
                    imageVector = CraftoraIcons.Location,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(spacing.iconSmall)
                )
                Text(
                    text = "${craft.region}, ${craft.state}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.height(spacing.sm))
            Text(
                text = craft.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun PopularCraftCard(
    craft: HomeCraftItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraElevatedCard(
        onClick = onClick,
        contentPadding = 0.dp,
        modifier = modifier.width(220.dp)
    ) {
        craft.imageRes?.let { resId ->
            Image(
                painter = painterResource(id = resId),
                contentDescription = craft.imageContentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f)
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 128.dp)
                .padding(spacing.lg),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(spacing.xs)) {
                Text(
                    text = craft.category,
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
                    text = craft.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(spacing.xs)
            ) {
                Icon(
                    imageVector = CraftoraIcons.Location,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(spacing.iconSmall)
                )
                Text(
                    text = craft.state,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun ContinueLearningCard(
    highlight: LearningHighlight,
    onOpenLearn: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraCard(
        onClick = onOpenLearn,
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(spacing.md)
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = CraftoraIcons.Learn,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(spacing.iconLarge)
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(spacing.xxs)
            ) {
                Text(
                    text = highlight.moduleTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = highlight.moduleSubtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Spacer(modifier = Modifier.height(spacing.md))
        CraftoraPrimaryButton(
            text = highlight.actionLabel,
            leadingIcon = CraftoraIcons.Forward,
            onClick = onOpenLearn,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

private val PreviewHomeFeed = HomeFeed(
    overview = AppOverview("Craftora", "Discover India's living craft heritage"),
    greeting = "Namaste",
    craftOfTheDay = HomeCraftItem(
        id = "thanjavur-doll",
        name = "Thanjavur Doll",
        region = "Thanjavur",
        state = "Tamil Nadu",
        category = "Terracotta & Clay",
        summary = "Traditional bobble-head clay doll handcrafted with a balanced curved base, recognized with a GI tag.",
        isCraftOfTheDay = true
    ),
    popularCrafts = listOf(
        HomeCraftItem(
            id = "kanchipuram-silk",
            name = "Kanchipuram Silk",
            region = "Kanchipuram",
            state = "Tamil Nadu",
            category = "Handloom Textile",
            summary = "Handwoven mulberry silk saree known for wide contrast borders and interlocking zari work."
        )
    ),
    continueLearning = LearningHighlight(
        moduleTitle = "Foundations of Indian Craft Traditions",
        moduleSubtitle = "Start exploring materials, regional styles, and GI-tagged heritage.",
        actionLabel = "Open Learn"
    )
)

@Preview(showBackground = true)
@Composable
private fun HomeScreenDarkPreview() {
    CraftoraTheme(darkTheme = true) {
        HomeScreenContent(
            uiState = HomeUiState.Success(
                feed = PreviewHomeFeed,
                searchQuery = "",
                filteredPopularCrafts = PreviewHomeFeed.popularCrafts,
                craftOfTheDayMatchesSearch = true
            ),
            onSearchQueryChange = {},
            onClearSearch = {},
            onSelectCraft = {},
            onDismissCraftDialog = {},
            onOpenNotifications = {},
            onDismissNotifications = {},
            onOpenLearn = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenLightPreview() {
    CraftoraTheme(darkTheme = false) {
        HomeScreenContent(
            uiState = HomeUiState.Success(
                feed = PreviewHomeFeed,
                searchQuery = "",
                filteredPopularCrafts = PreviewHomeFeed.popularCrafts,
                craftOfTheDayMatchesSearch = true
            ),
            onSearchQueryChange = {},
            onClearSearch = {},
            onSelectCraft = {},
            onDismissCraftDialog = {},
            onOpenNotifications = {},
            onDismissNotifications = {},
            onOpenLearn = {}
        )
    }
}
