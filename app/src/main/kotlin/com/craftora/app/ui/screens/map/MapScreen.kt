package com.craftora.app.ui.screens.map

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.craftora.app.data.local.CraftEntity
import com.craftora.app.data.model.StateCraftSummary
import com.craftora.app.data.repository.AllIndiaCraftRecords
import com.craftora.app.data.repository.CraftCatalog
import com.craftora.app.data.repository.FeaturedTamilNaduItem
import com.craftora.app.data.repository.IndiaMapLoader
import com.craftora.app.data.repository.IndiaStateCatalog
import com.craftora.app.data.repository.TamilNaduFeaturedCatalog
import com.craftora.app.ui.components.CraftoraCard
import com.craftora.app.ui.components.CraftoraElevatedCard
import com.craftora.app.ui.components.CraftoraIcons
import com.craftora.app.ui.components.CraftoraTextButton
import com.craftora.app.ui.components.InteractiveIndiaMap
import com.craftora.app.ui.theme.CraftoraTheme
import com.craftora.app.ui.theme.CraftoraThemeTokens

@Composable
fun MapScreen(
    modifier: Modifier = Modifier,
    onOpenCraft: ((String) -> Unit)? = null,
    viewModel: MapViewModel = viewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        if (uiState.mapData == null) {
            runCatching { IndiaMapLoader.loadFromAssets(context) }
                .onSuccess(viewModel::setMapData)
                .onFailure { viewModel.setMapError(it.message ?: "Unable to load India map") }
        }
    }

    MapScreenContent(
        uiState = uiState,
        onStateTap = viewModel::onStateSelected,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onClearSearch = viewModel::onClearSearch,
        onOpenDetails = {
            val matchedCraft = CraftCatalog.findByState(uiState.selectedState.name)
            if (matchedCraft != null && onOpenCraft != null) {
                onOpenCraft(matchedCraft.id)
            } else {
                viewModel.onOpenStateDetails()
            }
        },
        onOpenFeaturedCraft = onOpenCraft,
        onDismissDetails = viewModel::onDismissStateDetails,
        modifier = modifier
    )
}

/**
 * Craftora Map screen containing:
 * 1. "Discover by State" heading
 * 2. Accurate interactive geographical India map (all 28 states selectable & zoomable)
 * 3. One search bar below the map
 * 4. Compact selected-state card (plus the 5 featured Tamil Nadu districts when Tamil Nadu is selected)
 */
@Composable
internal fun MapScreenContent(
    uiState: MapUiState,
    onStateTap: (String) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onOpenDetails: () -> Unit,
    onDismissDetails: () -> Unit,
    modifier: Modifier = Modifier,
    onOpenFeaturedCraft: ((String) -> Unit)? = null
) {
    val spacing = CraftoraThemeTokens.spacing
    var activeTnItem by remember { mutableStateOf<FeaturedTamilNaduItem?>(null) }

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
            // 1. Heading
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.xs)) {
                    Text(
                        text = "Discover by State",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = "Tap any state on the map (pinch to zoom) or search below.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // 2. Accurate Interactive India Map Area
            item {
                CraftoraCard(contentPadding = spacing.sm) {
                    when {
                        uiState.mapError != null -> Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = uiState.mapError,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.error
                            )
                        }

                        uiState.mapData == null -> Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                        }

                        else -> InteractiveIndiaMap(
                            mapData = uiState.mapData,
                            selectedStateName = uiState.selectedState.name,
                            onStateSelected = onStateTap,
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                .clip(MaterialTheme.shapes.small)
                        )
                    }
                }
            }

            // 3. One Search Bar Below the Map
            item {
                Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                    OutlinedTextField(
                        value = uiState.searchQuery,
                        onValueChange = onSearchQueryChange,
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
                        trailingIcon = if (uiState.searchQuery.isNotEmpty()) {
                            {
                                IconButton(onClick = onClearSearch) {
                                    Icon(
                                        imageVector = CraftoraIcons.Close,
                                        contentDescription = "Clear state search",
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
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (uiState.searchQuery.isNotBlank()) {
                        if (uiState.searchMatches.isEmpty()) {
                            Text(
                                text = "No matching craft, state, or material found for \"${uiState.searchQuery.trim()}\".",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = spacing.xs)
                            )
                        } else {
                            CraftoraCard(contentPadding = spacing.xs) {
                                uiState.searchMatches.take(6).forEachIndexed { idx, record ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(MaterialTheme.shapes.small)
                                            .clickable { onStateTap(record.state) }
                                            .padding(
                                                horizontal = spacing.md,
                                                vertical = spacing.sm
                                            ),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = "${record.name} • ${record.state}",
                                                style = MaterialTheme.typography.titleSmall,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = "Materials: ${record.materials}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        Icon(
                                            imageVector = CraftoraIcons.ChevronRight,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.secondary,
                                            modifier = Modifier.size(spacing.iconMedium)
                                        )
                                    }
                                    if (idx < minOf(uiState.searchMatches.size, 6) - 1) {
                                        HorizontalDivider(color = CraftoraThemeTokens.colors.divider)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 4. Compact Selected-State Card (dynamically bound to verified craft record)
            item {
                CompactSelectedStateCard(
                    state = uiState.selectedState,
                    record = uiState.selectedCraftRecord,
                    onClick = onOpenDetails
                )
            }

            // 5. Exactly Five Featured Tamil Nadu Districts / Items (shown only when Tamil Nadu is selected)
            if (uiState.selectedState.name.equals("Tamil Nadu", ignoreCase = true)) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(spacing.xs)) {
                        Text(
                            text = "Featured Tamil Nadu Districts",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "Five GI-recognized regional traditions across Tamil Nadu.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                items(
                    items = TamilNaduFeaturedCatalog.featuredItems,
                    key = { it.id }
                ) { item ->
                    CraftoraCard(
                        onClick = {
                            val detailId = item.detailCraftId
                            if (detailId != null && onOpenFeaturedCraft != null) {
                                onOpenFeaturedCraft(detailId)
                            } else {
                                activeTnItem = item
                            }
                        },
                        contentPadding = spacing.cardPaddingCompact
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(spacing.md)
                        ) {
                            item.imageRes?.let { resId ->
                                Image(
                                    painter = painterResource(id = resId),
                                    contentDescription = "${item.district} — ${item.itemsTitle}",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(56.dp)
                                        .clip(MaterialTheme.shapes.small)
                                )
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(spacing.xxs)
                            ) {
                                Text(
                                    text = item.district.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.secondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = item.itemsTitle,
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = item.giNote,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Icon(
                                imageVector = CraftoraIcons.ChevronRight,
                                contentDescription = "View ${item.district}",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(spacing.iconMedium)
                            )
                        }
                    }
                }
            }
        }

        activeTnItem?.let { item ->
            AlertDialog(
                onDismissRequest = { activeTnItem = null },
                containerColor = MaterialTheme.colorScheme.surface,
                titleContentColor = MaterialTheme.colorScheme.onSurface,
                textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                title = {
                    Text(
                        text = item.itemsTitle,
                        style = MaterialTheme.typography.headlineSmall
                    )
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                        Text(
                            text = "${item.district}, Tamil Nadu • ${item.giNote}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = item.description,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = "Materials: ${item.materials}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Technique: ${item.technique}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (item.makingSteps.isNotEmpty()) {
                            Column(verticalArrangement = Arrangement.spacedBy(spacing.xxs)) {
                                Text(
                                    text = "Making Steps:",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                item.makingSteps.forEachIndexed { idx, step ->
                                    Text(
                                        text = "${idx + 1}. $step",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                        Text(
                            text = "Source: ${item.imageSource}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                confirmButton = {
                    CraftoraTextButton(
                        text = "Close",
                        onClick = { activeTnItem = null }
                    )
                }
            )
        }

        if (uiState.showDetailDialog) {
            val selected = uiState.selectedState
            val fullRecord = AllIndiaCraftRecords.findByState(selected.name)
            AlertDialog(
                onDismissRequest = onDismissDetails,
                containerColor = MaterialTheme.colorScheme.surface,
                titleContentColor = MaterialTheme.colorScheme.onSurface,
                textContentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                title = {
                    Text(
                        text = fullRecord?.name ?: selected.signatureCraft,
                        style = MaterialTheme.typography.headlineSmall
                    )
                },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                        Text(
                            text = "${fullRecord?.region ?: selected.region}, ${selected.name} • ${fullRecord?.category ?: "Traditional Craft"}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Text(
                            text = fullRecord?.summary ?: selected.heritageNote,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        if (fullRecord != null) {
                            Text(
                                text = "Materials: ${fullRecord.materials}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Technique: ${fullRecord.technique}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Source: ${fullRecord.imageSource}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                },
                confirmButton = {
                    CraftoraTextButton(
                        text = "Close",
                        onClick = onDismissDetails
                    )
                }
            )
        }
    }
}

@Composable
private fun CompactSelectedStateCard(
    state: StateCraftSummary,
    record: CraftEntity?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    CraftoraElevatedCard(
        onClick = onClick,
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
                    imageVector = CraftoraIcons.Location,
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
                    text = state.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${record?.name ?: state.signatureCraft} • ${record?.region ?: state.region}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                if (record != null) {
                    Text(
                        text = "Materials: ${record.materials}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Icon(
                imageVector = CraftoraIcons.ChevronRight,
                contentDescription = "View state details",
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(spacing.iconMedium)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MapScreenDarkPreview() {
    CraftoraTheme(darkTheme = true) {
        MapScreenContent(
            uiState = MapUiState(
                selectedState = IndiaStateCatalog.findByName("Tamil Nadu")!!
            ),
            onStateTap = {},
            onSearchQueryChange = {},
            onClearSearch = {},
            onOpenDetails = {},
            onDismissDetails = {}
        )
    }
}
