package com.app.haze

import androidx.compose.ui.unit.dp

object HazeConstants {
    const val STATIC_DROPLET_COUNT = 100
    const val RAIN_SPLASH_COUNT = 18
    const val ANIMATION_DURATION_MILLIS = 12000
    const val DROP_PHASE_THRESHOLD = 0.72f
    const val PATH_POINTS_COUNT = 45

    const val MIN_DROPLET_RADIUS_DP = 3f
    const val MAX_DROPLET_RADIUS_DP = 9f

    val MainBoxPaddingStart = 20.dp
    val MainBoxPaddingEnd = 20.dp
    val MainBoxPaddingTop = 60.dp
    val MainBoxPaddingBottom = 60.dp
    val MainBoxCornerRadius = 24.dp
    val MainBoxBorderWidth = 1.dp

    val EdgeSoftnessMain = 16.dp
    val EdgeSoftnessClear = 3.dp

    val TrailBaseWidthDp = 14.dp
    val TrailWidthVariationDp = 2.5.dp
    val TrailSwayPrimaryDp = 16.dp
    val TrailSwaySecondaryDp = 5.dp

    val HeadRadiusDp = 16.dp
    val HeadLengthDp = 56.dp

    val StrokeWidthMainShadow = 4.5.dp
    val StrokeWidthGlint = 1.2.dp
    val StrokeWidthCenterLine = 1.5.dp
    val StrokeWidthCausticArc = 2.dp
}
