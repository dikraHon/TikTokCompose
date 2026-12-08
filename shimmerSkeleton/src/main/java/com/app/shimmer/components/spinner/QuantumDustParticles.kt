package com.app.shimmer.components.spinner

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.core.theme.DaggerColors
import kotlin.math.cos
import kotlin.math.sin

fun DrawScope.drawQuantumDustParticles(
    center: Offset,
    fullRadius: Float,
    particleOrbitPhase: Float
) {
    val quantumCount = 7
    for (q in 0 until quantumCount) {
        val angleOffset = q * (2 * Math.PI / quantumCount)
        val currentAngle = particleOrbitPhase * (if (q % 2 == 0) 1f else -1.2f) + angleOffset
        val radiusScale = 0.45f + 0.25f * sin(currentAngle * 2.0).toFloat()
        val orbitRadius = fullRadius * radiusScale

        val px = center.x + (orbitRadius * cos(currentAngle)).toFloat()
        val py = center.y + (orbitRadius * sin(currentAngle)).toFloat()
        val particleAlpha = 0.3f + 0.6f * sin(currentAngle * 3.0).toFloat().coerceIn(0f, 1f)

        drawCircle(
            color = Color.White.copy(alpha = particleAlpha),
            radius = (2.2.dp).toPx(),
            center = Offset(px, py)
        )
        drawCircle(
            color = DaggerColors.AccentCyan.copy(alpha = particleAlpha * 0.5f),
            radius = (4.5.dp).toPx(),
            center = Offset(px, py)
        )
    }
}