package com.craftora.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Original geometric brand emblem for Craftora.
 * Combines a diamond handloom frame with a stylized terracotta vessel silhouette.
 */
@Composable
fun CraftoraBrandMark(
    modifier: Modifier = Modifier,
    size: Dp = 88.dp,
    primaryColor: Color = MaterialTheme.colorScheme.primary,
    accentColor: Color = MaterialTheme.colorScheme.secondary,
    highlightColor: Color = MaterialTheme.colorScheme.onBackground
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "Craftora emblem" }
    ) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f
        val cy = h / 2f
        val outerStroke = w * 0.032f
        val innerStroke = w * 0.022f

        // Subtle outer woven diamond frame
        val outerDiamond = Path().apply {
            moveTo(cx, h * 0.06f)
            lineTo(w * 0.94f, cy)
            lineTo(cx, h * 0.94f)
            lineTo(w * 0.06f, cy)
            close()
        }
        drawPath(
            path = outerDiamond,
            color = accentColor.copy(alpha = 0.85f),
            style = Stroke(width = outerStroke, join = StrokeJoin.Round)
        )

        // Inner rotated accent square representing loom interlacing
        val innerDiamond = Path().apply {
            moveTo(cx, h * 0.16f)
            lineTo(w * 0.84f, cy)
            lineTo(cx, h * 0.84f)
            lineTo(w * 0.16f, cy)
            close()
        }
        drawPath(
            path = innerDiamond,
            color = primaryColor.copy(alpha = 0.32f)
        )
        drawPath(
            path = innerDiamond,
            color = accentColor.copy(alpha = 0.45f),
            style = Stroke(width = innerStroke * 0.8f, join = StrokeJoin.Round)
        )

        // Corner heritage dots at cardinal points of the loom frame
        val dotRadius = w * 0.026f
        listOf(
            Offset(cx, h * 0.06f),
            Offset(w * 0.94f, cy),
            Offset(cx, h * 0.94f),
            Offset(w * 0.06f, cy)
        ).forEach { point ->
            drawCircle(color = highlightColor, radius = dotRadius, center = point)
        }

        // Stylized terracotta vessel silhouette centered inside the diamond
        val vessel = Path().apply {
            // Rim
            moveTo(cx - w * 0.11f, cy - h * 0.18f)
            lineTo(cx + w * 0.11f, cy - h * 0.18f)
            // Neck curving right into shoulder
            cubicTo(
                cx + w * 0.08f, cy - h * 0.11f,
                cx + w * 0.21f, cy - h * 0.06f,
                cx + w * 0.20f, cy + h * 0.07f
            )
            // Belly curving to base right
            cubicTo(
                cx + w * 0.19f, cy + h * 0.17f,
                cx + w * 0.11f, cy + h * 0.22f,
                cx + w * 0.08f, cy + h * 0.23f
            )
            // Base
            lineTo(cx - w * 0.08f, cy + h * 0.23f)
            // Belly left
            cubicTo(
                cx - w * 0.11f, cy + h * 0.22f,
                cx - w * 0.19f, cy + h * 0.17f,
                cx - w * 0.20f, cy + h * 0.07f
            )
            // Shoulder left back to rim
            cubicTo(
                cx - w * 0.21f, cy - h * 0.06f,
                cx - w * 0.08f, cy - h * 0.11f,
                cx - w * 0.11f, cy - h * 0.18f
            )
            close()
        }
        drawPath(path = vessel, color = primaryColor)

        // Delicate rim lip
        drawRoundRect(
            color = accentColor,
            topLeft = Offset(cx - w * 0.13f, cy - h * 0.21f),
            size = Size(w * 0.26f, h * 0.042f),
            cornerRadius = CornerRadius(w * 0.02f, w * 0.02f)
        )

        // Fine cream shoulder band motif on vessel
        drawLine(
            color = highlightColor.copy(alpha = 0.9f),
            start = Offset(cx - w * 0.15f, cy + h * 0.01f),
            end = Offset(cx + w * 0.15f, cy + h * 0.01f),
            strokeWidth = innerStroke * 0.9f,
            cap = StrokeCap.Round
        )
        drawCircle(
            color = highlightColor.copy(alpha = 0.9f),
            radius = w * 0.018f,
            center = Offset(cx, cy + h * 0.09f)
        )
    }
}
