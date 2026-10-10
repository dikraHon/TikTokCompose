package com.app.haze

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp

@Composable
fun StaticDropletsCanvas(
    droplets: List<DropletData>,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        droplets.forEach { drop ->
            val cx = drop.xRay * w
            val cy = drop.yRay * h
            val r = drop.radiusDp.dp.toPx()

            drawCircle(
                color = HazeColors.StaticShadow,
                center = Offset(cx + r * 0.15f, cy + r * 0.15f),
                radius = r
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        HazeColors.StaticBodyLight,
                        HazeColors.StaticBodyDark,
                        HazeColors.Transparent
                    ),
                    center = Offset(cx - r * 0.2f, cy - r * 0.2f),
                    radius = r * 1.2f
                ),
                radius = r,
                center = Offset(cx, cy)
            )

            drawCircle(
                color = HazeColors.StaticHighlight,
                radius = r * 0.25f,
                center = Offset(cx - r * 0.35f, cy - r * 0.35f)
            )
        }
    }
}
