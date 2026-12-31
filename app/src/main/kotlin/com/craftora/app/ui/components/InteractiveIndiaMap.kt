package com.craftora.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.craftora.app.data.model.IndiaMapData
import com.craftora.app.data.model.IndiaMapRegion
import com.craftora.app.data.repository.IndiaMapLoader
import com.craftora.app.ui.theme.CraftoraThemeTokens

private const val MIN_ZOOM = 1f
private const val MAX_ZOOM = 4f

private data class CachedRegion(
    val region: IndiaMapRegion,
    val paths: List<Path>
)

/**
 * High-precision interactive geographical map of India built directly from simplified
 * GeoJSON state/UT boundaries (zero approximate polygons). Supports accurate tap selection,
 * highlighting of all 28 official states, pinch-to-zoom, pan, and instant zoom reset.
 */
@Composable
fun InteractiveIndiaMap(
    mapData: IndiaMapData,
    selectedStateName: String,
    onStateSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val spacing = CraftoraThemeTokens.spacing
    val mapBackground = MaterialTheme.colorScheme.background
    val stateFill = MaterialTheme.colorScheme.surfaceVariant
    val utFill = MaterialTheme.colorScheme.surface
    val selectedFill = MaterialTheme.colorScheme.primary
    val borderColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.65f)
    val selectedBorderColor = MaterialTheme.colorScheme.onBackground
    val markerColor = MaterialTheme.colorScheme.onPrimary

    var zoom by remember { mutableFloatStateOf(MIN_ZOOM) }
    var pan by remember { mutableStateOf(Offset.Zero) }

    // Pre-build normalized vector Path objects once per loaded map dataset
    val cachedRegions = remember(mapData) {
        mapData.regions.map { region ->
            val paths = region.polygons.mapNotNull { polygon ->
                if (polygon.points.size < 3) return@mapNotNull null
                Path().apply {
                    val first = polygon.points.first()
                    moveTo(first.x, first.y)
                    for (i in 1 until polygon.points.size) {
                        val pt = polygon.points[i]
                        lineTo(pt.x, pt.y)
                    }
                    close()
                }
            }
            CachedRegion(region = region, paths = paths)
        }
    }

    Box(
        modifier = modifier
            .background(mapBackground)
            .clipToBounds()
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .semantics { contentDescription = "Interactive geographical map of India" }
                .pointerInput(mapData) {
                    detectTransformGestures { _, panChange, zoomChange, _ ->
                        val newZoom = (zoom * zoomChange).coerceIn(MIN_ZOOM, MAX_ZOOM)
                        zoom = newZoom
                        if (newZoom <= 1.01f) {
                            pan = Offset.Zero
                        } else {
                            val maxPanX = size.width * (newZoom - 1f) * 0.5f
                            val maxPanY = size.height * (newZoom - 1f) * 0.5f
                            pan = Offset(
                                x = (pan.x + panChange.x).coerceIn(-maxPanX, maxPanX),
                                y = (pan.y + panChange.y).coerceIn(-maxPanY, maxPanY)
                            )
                        }
                    }
                }
                .pointerInput(mapData) {
                    detectTapGestures(
                        onDoubleTap = {
                            if (zoom > 1.05f) {
                                zoom = MIN_ZOOM
                                pan = Offset.Zero
                            } else {
                                zoom = 2f
                            }
                        },
                        onTap = { tapOffset ->
                            val pad = size.width * 0.03f
                            val drawableW = size.width - pad * 2f
                            val drawableH = size.height - pad * 2f
                            val baseScale = minOf(
                                drawableW / mapData.viewBoxWidth,
                                drawableH / mapData.viewBoxHeight
                            )
                            val baseOffsetX = (size.width - mapData.viewBoxWidth * baseScale) / 2f
                            val baseOffsetY = (size.height - mapData.viewBoxHeight * baseScale) / 2f

                            val cx = size.width / 2f
                            val cy = size.height / 2f
                            val unpannedX = (tapOffset.x - cx - pan.x) / zoom + cx
                            val unpannedY = (tapOffset.y - cy - pan.y) / zoom + cy
                            val mapX = (unpannedX - baseOffsetX) / baseScale
                            val mapY = (unpannedY - baseOffsetY) / baseScale

                            IndiaMapLoader.findStateAtPoint(mapData, mapX, mapY)?.let { hitState ->
                                onStateSelected(hitState)
                            }
                        }
                    )
                }
        ) {
            val pad = size.width * 0.03f
            val drawableW = size.width - pad * 2f
            val drawableH = size.height - pad * 2f
            val baseScale = minOf(
                drawableW / mapData.viewBoxWidth,
                drawableH / mapData.viewBoxHeight
            )
            val baseOffsetX = (size.width - mapData.viewBoxWidth * baseScale) / 2f
            val baseOffsetY = (size.height - mapData.viewBoxHeight * baseScale) / 2f
            val effectiveScale = baseScale * zoom

            // Keep border stroke widths visually consistent regardless of zoom level
            val normalStroke = Stroke(
                width = (1.1.dp.toPx() / effectiveScale),
                join = StrokeJoin.Round
            )
            val selectedStroke = Stroke(
                width = (2.1.dp.toPx() / effectiveScale),
                join = StrokeJoin.Round
            )

            withTransform({
                translate(left = pan.x, top = pan.y)
                scale(scaleX = zoom, scaleY = zoom, pivot = Offset(size.width / 2f, size.height / 2f))
                translate(left = baseOffsetX, top = baseOffsetY)
                scale(scaleX = baseScale, scaleY = baseScale, pivot = Offset.Zero)
            }) {
                var selectedRegion: CachedRegion? = null

                cachedRegions.forEach { cached ->
                    if (cached.region.isState &&
                        cached.region.name.equals(selectedStateName, ignoreCase = true)
                    ) {
                        selectedRegion = cached
                        return@forEach
                    }
                    val fill = if (cached.region.isState) stateFill else utFill
                    cached.paths.forEach { path ->
                        drawPath(path = path, color = fill)
                        drawPath(path = path, color = borderColor, style = normalStroke)
                    }
                }

                // Render selected state last so its terracotta highlight and border stay crisp
                selectedRegion?.let { selected ->
                    selected.paths.forEach { path ->
                        drawPath(path = path, color = selectedFill)
                        drawPath(path = path, color = selectedBorderColor, style = selectedStroke)
                    }
                    val pinCenter = Offset(selected.region.centroidX, selected.region.centroidY)
                    drawCircle(
                        color = markerColor,
                        radius = 4.2.dp.toPx() / effectiveScale,
                        center = pinCenter
                    )
                    drawCircle(
                        color = selectedBorderColor,
                        radius = 6.8.dp.toPx() / effectiveScale,
                        center = pinCenter,
                        style = Stroke(width = 1.4.dp.toPx() / effectiveScale)
                    )
                }
            }
        }

        // Unobtrusive active state pill inside bottom-left corner of the map frame
        Surface(
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
            shape = RoundedCornerShape(10.dp),
            tonalElevation = 0.dp,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = spacing.sm, bottom = spacing.sm, end = spacing.xxl)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(spacing.xs),
                modifier = Modifier.padding(horizontal = spacing.sm, vertical = spacing.xs)
            ) {
                Icon(
                    imageVector = CraftoraIcons.Location,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(14.dp)
                )
                Text(
                    text = selectedStateName,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        // Reset zoom button appears only while zoomed in
        if (zoom > 1.05f) {
            CraftoraIconButton(
                icon = CraftoraIcons.Refresh,
                contentDescription = "Reset map zoom",
                onClick = {
                    zoom = MIN_ZOOM
                    pan = Offset.Zero
                },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(spacing.xs)
                    .clip(MaterialTheme.shapes.small)
            )
        }
    }
}
