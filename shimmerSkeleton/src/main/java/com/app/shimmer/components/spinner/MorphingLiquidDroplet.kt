package com.app.shimmer.components.spinner

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.core.theme.DaggerColors
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawMorphingLiquidDroplet(
    center: Offset,
    fullRadius: Float,
    progress: Float?,
    morphPhase1: Float,
    morphPhase2: Float,
    splashAnimValue: Float
) {
    val pointCount = 8
    val angleStep = (2 * Math.PI / pointCount)
    val dropletPoints = ArrayList<Offset>()

    val progressFactor = (progress ?: 0.35f).coerceIn(0f, 1f)
    val baseDropletRadius = fullRadius * (0.22f + 0.16f * progressFactor)
    val splashIntensity = splashAnimValue * 0.38f

    for (i in 0 until pointCount) {
        val angle = i * angleStep
        val rOffset = (
            sin(3 * angle + morphPhase1) * 0.24f +
            cos(2 * angle + morphPhase2) * 0.18f +
            sin(5 * angle + morphPhase1 * 1.3f) * 0.10f +
            sin(12 * angle + morphPhase1 * 3f) * splashIntensity
        ).toFloat()

        val currentRadius = baseDropletRadius * (1f + rOffset)
        val px = center.x + (currentRadius * cos(angle)).toFloat()
        val py = center.y + (currentRadius * sin(angle)).toFloat()
        dropletPoints.add(Offset(px, py))
    }

    val dropletPath = Path()
    if (dropletPoints.isNotEmpty()) {
        val firstMid = Offset(
            (dropletPoints[0].x + dropletPoints.last().x) / 2f,
            (dropletPoints[0].y + dropletPoints.last().y) / 2f
        )
        dropletPath.moveTo(firstMid.x, firstMid.y)

        for (i in dropletPoints.indices) {
            val p0 = dropletPoints[i]
            val p1 = dropletPoints[(i + 1) % dropletPoints.size]
            val midX = (p0.x + p1.x) / 2f
            val midY = (p0.y + p1.y) / 2f
            dropletPath.quadraticTo(p0.x, p0.y, midX, midY)
        }
        dropletPath.close()
    }

    drawPath(
        path = dropletPath,
        brush = Brush.radialGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.95f),
                DaggerColors.AccentCyan,
                DaggerColors.AccentCyan.copy(alpha = 0.6f),
                Color(0xFF0F172A)
            ),
            center = Offset(center.x - baseDropletRadius * 0.3f, center.y - baseDropletRadius * 0.3f),
            radius = baseDropletRadius * 1.4f
        )
    )

    drawPath(
        path = dropletPath,
        brush = Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.9f),
                DaggerColors.AccentCyan.copy(alpha = 0.6f),
                Color.White.copy(alpha = 0.3f)
            )
        ),
        style = Stroke(width = 1.8.dp.toPx())
    )

    val highlightOffset = Offset(
        center.x - baseDropletRadius * 0.35f,
        center.y - baseDropletRadius * 0.35f
    )
    drawCircle(
        color = Color.White.copy(alpha = 0.9f),
        radius = 3.5.dp.toPx(),
        center = highlightOffset
    )
}