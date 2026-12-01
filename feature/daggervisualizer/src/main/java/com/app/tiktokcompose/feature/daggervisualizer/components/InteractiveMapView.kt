package com.app.tiktokcompose.feature.daggervisualizer.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculateCentroid
import androidx.compose.foundation.gestures.calculateCentroidSize
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.PointerInputScope
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.feature.daggervisualizer.graph.GraphNode
import kotlin.math.abs

@Composable
fun InteractiveMapView(
    graphNodes: List<GraphNode>,
    isSimulating: Boolean,
    onRunSimulation: () -> Unit,
    onNodeClick: (GraphNode) -> Unit,
    modifier: Modifier = Modifier
) {
    var zoomScale by remember { mutableFloatStateOf(0.65f) }
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .clipToBounds()
            .pointerInput(Unit) {
                detectTransformGesturesInitialPass { _, pan, zoom ->
                    zoomScale = (zoomScale * zoom).coerceIn(0.25f, 2.5f)
                    offsetX += pan.x
                    offsetY += pan.y
                }
            }
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = zoomScale
                    scaleY = zoomScale
                    translationX = offsetX
                    translationY = offsetY
                    transformOrigin = TransformOrigin(
                        pivotFractionX = 0.5f,
                        pivotFractionY = 0.5f
                    )
                }
        ) {
            val gridSpacing = 40.dp.toPx()
            val gridColor = Color(0xFF1E293B).copy(alpha = 0.5f)

            var x = -size.width * 6
            while (x < size.width * 7) {
                drawLine(
                    color = gridColor,
                    start = Offset(x, -size.height * 6),
                    end = Offset(x, size.height * 7),
                    strokeWidth = 1f
                )
                x += gridSpacing
            }

            var y = -size.height * 6
            while (y < size.height * 7) {
                drawLine(
                    color = gridColor,
                    start = Offset(-size.width * 6, y),
                    end = Offset(size.width * 7, y),
                    strokeWidth = 1f
                )
                y += gridSpacing
            }
        }

        MapTreeContent(
            graphNodes = graphNodes,
            isSimulating = isSimulating,
            onRunSimulation = onRunSimulation,
            onNodeClick = onNodeClick,
            zoomScale = zoomScale,
            offsetX = offsetX,
            offsetY = offsetY
        )

        MapZoomControls(
            zoomScale = zoomScale,
            onZoomIn = { zoomScale = (zoomScale + 0.15f).coerceAtMost(2.5f) },
            onZoomOut = { zoomScale = (zoomScale - 0.15f).coerceAtLeast(0.25f) },
            onResetZoom = {
                zoomScale = 0.65f
                offsetX = 0f
                offsetY = 0f
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        )
    }
}

private suspend fun PointerInputScope.detectTransformGesturesInitialPass(
    onGesture: (centroid: Offset, pan: Offset, zoom: Float) -> Unit
) {
    awaitEachGesture {
        var zoom = 1f
        var pan = Offset.Zero
        var pastTouchSlop = false
        val touchSlop = viewConfiguration.touchSlop

        awaitFirstDown(pass = PointerEventPass.Initial)

        do {
            val event = awaitPointerEvent(pass = PointerEventPass.Initial)
            val canceled = event.changes.any { it.isConsumed }

            if (!canceled) {
                val zoomChange = event.calculateZoom()
                val panChange = event.calculatePan()

                if (!pastTouchSlop) {
                    zoom *= zoomChange
                    pan += panChange

                    val centroidSize = event.calculateCentroidSize()
                    val zoomMotion = abs(1 - zoom) * centroidSize
                    val panMotion = pan.getDistance()

                    if (zoomMotion > touchSlop || panMotion > touchSlop) {
                        pastTouchSlop = true
                    }
                }

                if (pastTouchSlop) {
                    val centroid = event.calculateCentroid()
                    if (zoomChange != 1f || panChange != Offset.Zero) {
                        onGesture(centroid, panChange, zoomChange)
                    }
                    event.changes.forEach { it.consume() }
                }
            }
        } while (!canceled && event.changes.any { it.pressed })
    }
}
