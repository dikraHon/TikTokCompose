package com.app.haze

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp

@Composable
fun OrganicDropletOverlays(
    pathInfo: OrganicPathInfo,
    modifier: Modifier = Modifier
) {
    val density = LocalDensity.current

    Canvas(modifier = modifier.fillMaxSize()) {
        if (!pathInfo.path.isEmpty) {
            drawPath(
                path = pathInfo.path,
                color = HazeColors.TrailShadow,
                style = Stroke(width = with(density) { HazeConstants.StrokeWidthMainShadow.toPx() })
            )

            drawPath(
                path = pathInfo.path,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        HazeColors.TrailGradientTop,
                        HazeColors.TrailGradientBottom
                    )
                )
            )

            drawPath(
                path = pathInfo.path,
                color = HazeColors.Transparent,
                style = Stroke(width = with(density) { HazeConstants.StrokeWidthGlint.toPx() })
            )

            if (!pathInfo.centerLinePath.isEmpty) {
                drawPath(
                    path = pathInfo.centerLinePath,
                    color = HazeColors.Transparent,
                    style = Stroke(width = with(density) { HazeConstants.StrokeWidthCenterLine.toPx() })
                )
            }

            val hc = pathInfo.headCenter
            val hr = pathInfo.headRadius
            val hl = pathInfo.headLength

            if (hc != Offset.Zero && hr > 0f) {
                val shadowOffsetY = with(density) { 4.dp.toPx() }
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            HazeColors.HeadShadow,
                            HazeColors.Transparent
                        ),
                        center = Offset(hc.x + hr * 0.2f, hc.y + hl * 0.5f + shadowOffsetY),
                        radius = hr * 1.4f
                    ),
                    radius = hr * 1.4f,
                    center = Offset(hc.x + hr * 0.2f, hc.y + hl * 0.5f + shadowOffsetY)
                )

                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            HazeColors.HeadFocusLight,
                            HazeColors.HeadFocusBlue,
                            HazeColors.Transparent
                        ),
                        center = Offset(hc.x + hr * 0.15f, hc.y + hl * 0.55f),
                        radius = hr * 1.2f
                    ),
                    radius = hr * 1.2f,
                    center = Offset(hc.x, hc.y + hl * 0.5f)
                )

                drawOval(
                    color = HazeColors.HeadGlint,
                    topLeft = Offset(hc.x - hr * 0.55f, hc.y + hl * 0.18f),
                    size = Size(hr * 0.65f, hl * 0.25f)
                )

                drawArc(
                    color = HazeColors.HeadCausticArc,
                    startAngle = 25f,
                    sweepAngle = 130f,
                    useCenter = false,
                    topLeft = Offset(hc.x - hr * 0.85f, hc.y + hl * 0.35f),
                    size = Size(hr * 1.7f, hl * 0.45f),
                    style = Stroke(width = with(density) { HazeConstants.StrokeWidthCausticArc.toPx() })
                )
            }
        }
    }
}
