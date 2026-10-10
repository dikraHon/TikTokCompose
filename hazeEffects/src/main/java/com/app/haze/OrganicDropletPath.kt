package com.app.haze

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.Density
import kotlin.math.cos
import kotlin.math.sin

fun calculateNonLinearDropProgress(rawProgress: Float): Float {
    return when {
        rawProgress < 0.20f -> {
            val t = rawProgress / 0.20f
            0.10f * (t * t)
        }
        rawProgress < 0.50f -> {
            val t = (rawProgress - 0.20f) / 0.30f
            0.10f + 0.45f * (t * t * (3f - 2f * t))
        }
        rawProgress < 0.75f -> {
            val t = (rawProgress - 0.50f) / 0.25f
            0.55f + 0.15f * (1f - (1f - t) * (1f - t))
        }
        else -> {
            val t = (rawProgress - 0.75f) / 0.25f
            0.70f + 0.30f * (t * t)
        }
    }
}

fun buildOrganicDropletPath(
    w: Float,
    h: Float,
    dropProgress: Float,
    fadeProgress: Float,
    density: Density
): OrganicPathInfo {
    val path = Path()
    val centerLinePath = Path()
    val emptyInfo = OrganicPathInfo(path, centerLinePath, Offset.Zero, 0f, 0f)

    if (dropProgress <= 0.02f || fadeProgress >= 0.98f || fadeProgress >= dropProgress) {
        return emptyInfo
    }

    val trailPoints = mutableListOf<Offset>()
    val widths = mutableListOf<Float>()

    val swayPrimaryPx = with(density) { HazeConstants.TrailSwayPrimaryDp.toPx() }
    val swaySecondaryPx = with(density) { HazeConstants.TrailSwaySecondaryDp.toPx() }
    val baseWidthPx = with(density) { HazeConstants.TrailBaseWidthDp.toPx() }
    val variationPx = with(density) { HazeConstants.TrailWidthVariationDp.toPx() }

    for (i in 0..HazeConstants.PATH_POINTS_COUNT) {
        val linearP = fadeProgress + (i.toFloat() / HazeConstants.PATH_POINTS_COUNT) * (dropProgress - fadeProgress)
        val nonLinearP = calculateNonLinearDropProgress(linearP)
        val py = nonLinearP * h
        val px = w * 0.5f +
                (sin(nonLinearP * Math.PI * 6).toFloat() * swayPrimaryPx) +
                (cos(nonLinearP * Math.PI * 14).toFloat() * swaySecondaryPx)

        val currentWidth = baseWidthPx + (sin(nonLinearP * Math.PI * 16).toFloat() * variationPx)

        trailPoints.add(Offset(px, py))
        widths.add(currentWidth)
    }

    if (trailPoints.size < 2) return emptyInfo

    centerLinePath.moveTo(trailPoints.first().x, trailPoints.first().y)
    for (i in 1 until trailPoints.size) {
        centerLinePath.lineTo(trailPoints[i].x, trailPoints[i].y)
    }

    val leftPoints = mutableListOf<Offset>()
    val rightPoints = mutableListOf<Offset>()

    for (i in trailPoints.indices) {
        val pt = trailPoints[i]
        val width = widths[i]

        val nextPt = if (i < trailPoints.size - 1) trailPoints[i + 1] else trailPoints[i]
        val prevPt = if (i > 0) trailPoints[i - 1] else trailPoints[i]

        val dx = nextPt.x - prevPt.x
        val dy = nextPt.y - prevPt.y
        val angle = kotlin.math.atan2(dy, dx)
        val normalAngle = angle + (Math.PI / 2.0)

        val nx = (cos(normalAngle) * width * 0.5f).toFloat()
        val ny = (sin(normalAngle) * width * 0.5f).toFloat()

        leftPoints.add(Offset(pt.x + nx, pt.y + ny))
        rightPoints.add(Offset(pt.x - nx, pt.y - ny))
    }

    val topStart = trailPoints.first()
    val topWidth = widths.first()
    path.moveTo(leftPoints.first().x, leftPoints.first().y)

    path.cubicTo(
        leftPoints.first().x, topStart.y - topWidth * 0.8f,
        rightPoints.first().x, topStart.y - topWidth * 0.8f,
        rightPoints.first().x, rightPoints.first().y
    )

    for (i in 1 until rightPoints.size - 1) {
        path.lineTo(rightPoints[i].x, rightPoints[i].y)
    }

    val headCenter = trailPoints.last()
    val headRadius = with(density) { HazeConstants.HeadRadiusDp.toPx() }
    val headLength = with(density) { HazeConstants.HeadLengthDp.toPx() }

    val lastRight = rightPoints.last()
    val lastLeft = leftPoints.last()

    path.cubicTo(
        lastRight.x + headRadius * 0.35f, headCenter.y + headLength * 0.15f,
        headCenter.x + headRadius, headCenter.y + headLength * 0.35f,
        headCenter.x + headRadius, headCenter.y + headLength * 0.60f
    )

    path.cubicTo(
        headCenter.x + headRadius, headCenter.y + headLength * 0.90f,
        headCenter.x - headRadius, headCenter.y + headLength * 0.90f,
        headCenter.x - headRadius, headCenter.y + headLength * 0.60f
    )

    path.cubicTo(
        headCenter.x - headRadius, headCenter.y + headLength * 0.35f,
        lastLeft.x - headRadius * 0.35f, headCenter.y + headLength * 0.15f,
        lastLeft.x, lastLeft.y
    )

    for (i in leftPoints.size - 2 downTo 1) {
        path.lineTo(leftPoints[i].x, leftPoints[i].y)
    }

    path.close()
    return OrganicPathInfo(path, centerLinePath, headCenter, headRadius, headLength)
}
