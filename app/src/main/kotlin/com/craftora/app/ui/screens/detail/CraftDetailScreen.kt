package com.craftora.app.ui.screens.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.craftora.app.data.model.AtAGlanceItem
import com.craftora.app.data.model.CraftDetail
import com.craftora.app.data.model.CraftStep
import com.craftora.app.data.repository.BookmarkRepository
import com.craftora.app.data.repository.CraftCatalog
import com.craftora.app.data.repository.InMemoryBookmarkRepository
import com.craftora.app.ui.components.CraftoraCard
import com.craftora.app.ui.components.CraftoraElevatedCard
import com.craftora.app.ui.components.CraftoraIconButton
import com.craftora.app.ui.components.CraftoraIcons
import com.craftora.app.ui.components.CraftoraOutlinedCard
import com.craftora.app.ui.theme.CraftoraTheme
import com.craftora.app.ui.theme.CraftoraThemeTokens

/**
 * Craft Details screen containing strictly:
 * 1. One Main Photograph (genuine, verified CC photo — NO Gallery section)
 * 2. Craft Information
 * 3. History
 * 4. Cultural Significance
 * 5. Materials
 * 6. Tools
 * 7. At a Glance
 * 8. Related Crafts
 * 9. How It's Made
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CraftDetailScreen(
    craftId: String,
    onBack: () -> Unit,
    onOpenCraft: (String) -> Unit,
    modifier: Modifier = Modifier,
    bookmarkRepository: BookmarkRepository = InMemoryBookmarkRepository,
    viewModel: CraftDetailViewModel = viewModel(key = craftId) {
        CraftDetailViewModel(craftId = craftId, bookmarkRepository = bookmarkRepository)
    }
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val craft = uiState.craft
    if (craft == null) {
        Surface(
            modifier = modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .padding(CraftoraThemeTokens.spacing.xxl),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(CraftoraThemeTokens.spacing.md)
                ) {
                    Text(
                        text = "Craft details unavailable.",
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

    CraftDetailContent(
        craft = craft,
        relatedCrafts = uiState.relatedCrafts,
        isBookmarked = uiState.isBookmarked,
        onToggleBookmark = viewModel::onToggleBookmark,
        onBack = onBack,
        onOpenCraft = onOpenCraft,
        modifier = modifier
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun CraftDetailContent(
    craft: CraftDetail,
    relatedCrafts: List<CraftDetail>,
    onBack: () -> Unit,
    onOpenCraft: (String) -> Unit,
    modifier: Modifier = Modifier,
    isBookmarked: Boolean = false,
    onToggleBookmark: () -> Unit = {}
) {
    val spacing = CraftoraThemeTokens.spacing

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            contentPadding = PaddingValues(bottom = spacing.xxxl),
            verticalArrangement = Arrangement.spacedBy(spacing.xl)
        ) {
            // 1. One Main Photograph (genuine verified photograph; NO gallery)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.xs)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 3f)
                    ) {
                        Image(
                            painter = painterResource(id = craft.imageRes),
                            contentDescription = craft.imageContentDescription,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        // Subtle top & bottom gradient scrim for legible controls and title
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            Color(0x661C120E),
                                            Color.Transparent,
                                            Color(0xCC1C120E)
                                        )
                                    )
                                )
                        )
                        CraftoraIconButton(
                            icon = CraftoraIcons.Back,
                            contentDescription = "Back",
                            onClick = onBack,
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .statusBarsPadding()
                                .padding(spacing.md)
                        )
                        CraftoraIconButton(
                            icon = if (isBookmarked) CraftoraIcons.Saved else CraftoraIcons.SavedOutlined,
                            contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark craft",
                            onClick = onToggleBookmark,
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .statusBarsPadding()
                                .padding(spacing.md)
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .fillMaxWidth()
                                .padding(spacing.lg),
                            verticalArrangement = Arrangement.spacedBy(spacing.xs)
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(MaterialTheme.colorScheme.primary)
                                    .padding(horizontal = spacing.sm, vertical = spacing.xxs)
                            ) {
                                Text(
                                    text = craft.category.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    maxLines = 1
                                )
                            }
                            Text(
                                text = craft.name,
                                style = MaterialTheme.typography.headlineLarge,
                                color = Color(0xFFF8EEDC),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(spacing.xs)
                            ) {
                                Icon(
                                    imageVector = CraftoraIcons.Location,
                                    contentDescription = null,
                                    tint = Color(0xFFC58B63),
                                    modifier = Modifier.size(spacing.iconSmall)
                                )
                                Text(
                                    text = "${craft.region}, ${craft.state}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color(0xFFD6C2AC),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                    Text(
                        text = craft.photoCredit,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                    )
                }
            }

            // 2. Craft Information (+ core technique & collective artisan tradition note)
            item {
                Column(
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal),
                    verticalArrangement = Arrangement.spacedBy(spacing.sm)
                ) {
                    DetailSectionTitle("Craft Information")
                    CraftoraCard {
                        Text(
                            text = craft.craftInformation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = spacing.sm),
                            color = CraftoraThemeTokens.colors.divider
                        )
                        Text(
                            text = "TECHNIQUE",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.height(spacing.xxs))
                        Text(
                            text = craft.technique,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = spacing.sm),
                            color = CraftoraThemeTokens.colors.divider
                        )
                        Text(
                            text = "ARTISAN TRADITION",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.height(spacing.xxs))
                        Text(
                            text = craft.artisanTraditionStory,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // 3. History
            item {
                DetailNarrativeSection(
                    title = "History",
                    body = craft.history,
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                )
            }

            // 4. Cultural Significance
            item {
                DetailNarrativeSection(
                    title = "Cultural Significance",
                    body = craft.culturalSignificance,
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                )
            }

            // 5. Materials
            item {
                Column(
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal),
                    verticalArrangement = Arrangement.spacedBy(spacing.sm)
                ) {
                    DetailSectionTitle("Materials")
                    CraftoraCard {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(spacing.sm),
                            verticalArrangement = Arrangement.spacedBy(spacing.sm)
                        ) {
                            craft.materials.forEach { material ->
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(CraftoraThemeTokens.colors.badgeBackground)
                                        .padding(
                                            horizontal = spacing.md,
                                            vertical = spacing.xs + 2.dp
                                        )
                                ) {
                                    Text(
                                        text = material,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = CraftoraThemeTokens.colors.badgeContent
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 6. Tools
            item {
                Column(
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal),
                    verticalArrangement = Arrangement.spacedBy(spacing.sm)
                ) {
                    DetailSectionTitle("Tools")
                    CraftoraCard {
                        craft.tools.forEachIndexed { index, tool ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(spacing.md),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = spacing.xs)
                            ) {
                                Icon(
                                    imageVector = CraftoraIcons.Craftsmanship,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(spacing.iconMedium)
                                )
                                Text(
                                    text = tool,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            if (index < craft.tools.lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = spacing.xs),
                                    color = CraftoraThemeTokens.colors.divider
                                )
                            }
                        }
                    }
                }
            }

            // 7. At a Glance
            item {
                Column(
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal),
                    verticalArrangement = Arrangement.spacedBy(spacing.sm)
                ) {
                    DetailSectionTitle("At a Glance")
                    CraftoraOutlinedCard {
                        craft.atAGlance.chunked(2).forEachIndexed { rowIdx, pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(spacing.md)
                            ) {
                                pair.forEach { item ->
                                    AtAGlanceCell(
                                        item = item,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                if (pair.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                            if (rowIdx < craft.atAGlance.chunked(2).lastIndex) {
                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = spacing.sm),
                                    color = CraftoraThemeTokens.colors.divider
                                )
                            }
                        }
                    }
                }
            }

            // 8. Related Crafts
            if (relatedCrafts.isNotEmpty()) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                        DetailSectionTitle(
                            title = "Related Crafts",
                            modifier = Modifier.padding(horizontal = spacing.screenHorizontal)
                        )
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = spacing.screenHorizontal),
                            horizontalArrangement = Arrangement.spacedBy(spacing.md)
                        ) {
                            items(items = relatedCrafts, key = { it.id }) { related ->
                                RelatedCraftCard(
                                    craft = related,
                                    onClick = { onOpenCraft(related.id) }
                                )
                            }
                        }
                    }
                }
            }

            // 9. How It's Made
            item {
                Column(
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal),
                    verticalArrangement = Arrangement.spacedBy(spacing.sm)
                ) {
                    DetailSectionTitle("How It's Made")
                    Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                        craft.howItsMade.forEach { step ->
                            HowItsMadeStepCard(step = step)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailSectionTitle(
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
private fun DetailNarrativeSection(
    title: String,
    body: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(CraftoraThemeTokens.spacing.sm)
    ) {
        DetailSectionTitle(title)
        CraftoraCard {
            Text(
                text = body,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun AtAGlanceCell(
    item: AtAGlanceItem,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(CraftoraThemeTokens.spacing.xxs)
    ) {
        Text(
            text = item.label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.secondary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = item.value,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun RelatedCraftCard(
    craft: CraftDetail,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraElevatedCard(
        onClick = onClick,
        contentPadding = 0.dp,
        modifier = modifier.width(176.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = craft.imageRes),
                contentDescription = craft.imageContentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f)
            )
            Column(
                modifier = Modifier.padding(spacing.md),
                verticalArrangement = Arrangement.spacedBy(spacing.xxs)
            ) {
                Text(
                    text = craft.name,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = craft.state,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun HowItsMadeStepCard(
    step: CraftStep,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraCard(
        contentPadding = spacing.cardPaddingCompact,
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(spacing.md)
        ) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = step.stepNumber.toString(),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(spacing.xxs)
            ) {
                Text(
                    text = step.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = step.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CraftDetailDarkPreview() {
    CraftoraTheme(darkTheme = true) {
        CraftDetailScreen(
            craftId = "thanjavur-doll",
            onBack = {},
            onOpenCraft = {}
        )
    }
}
