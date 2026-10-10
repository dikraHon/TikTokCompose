package com.app.haze

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path

data class DropletData(
    val xRay: Float,
    val yRay: Float,
    val radiusDp: Float
)

data class OrganicPathInfo(
    val path: Path,
    val centerLinePath: Path,
    val headCenter: Offset,
    val headRadius: Float,
    val headLength: Float
)

data class RainSplashParticle(
    val id: Int,
    val xRel: Float,
    val yRel: Float,
    val startProgress: Float,
    val maxRadiusDp: Float,
    val splashAngleOffsets: List<Float>
)
