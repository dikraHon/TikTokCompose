package com.app.tiktokcompose.feature.daggervisualizer.components.mininode

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.feature.daggervisualizer.components.mininode.parts.NodeFooter
import com.app.tiktokcompose.feature.daggervisualizer.components.mininode.parts.NodeHeader
import com.app.tiktokcompose.feature.daggervisualizer.graph.GraphNode
import kotlinx.coroutines.delay

@Composable
fun MiniNodeCard(
    node: GraphNode,
    modifier: Modifier = Modifier,
    staggeredIndex: Int = 0,
    onNodeClick: (GraphNode) -> Unit = {},
) {
    val nodeColor = node.type.toAccentColor()
    val density = LocalDensity.current.density

    var isVisible by remember { mutableStateOf(false) }

    LaunchedEffect(node.id) {
        delay((staggeredIndex * 130L).coerceAtLeast(0L))
        isVisible = true
    }

    val alphaAnim by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "EntranceAlpha"
    )

    val scaleAnim by animateFloatAsState(
        targetValue = if (isVisible) 1f else 0.1f,
        animationSpec = spring(
            dampingRatio = 0.38f,
            stiffness = Spring.StiffnessMediumLow
        ),
        label = "EntranceScalePulse"
    )

    val anims = rememberMiniNodeCardAnimations(
        isHighlighted = node.isHighlighted,
        isCreated = node.isCreated,
    )

    val style = buildMiniNodeCardStyle(
        isHighlighted = node.isHighlighted,
        isCreated = node.isCreated,
        nodeColor = nodeColor,
        pulsingBorderColor = anims.pulseBorderColor,
    )

    val shape = RoundedCornerShape(16.dp)

    Box(
        modifier = modifier
            .width(260.dp)
            .height(118.dp)
            .graphicsLayer {
                alpha = alphaAnim
                scaleX = anims.scale * scaleAnim
                scaleY = anims.scale * scaleAnim
                rotationX = anims.rotationX
                rotationY = anims.rotationY
                translationY = anims.floatY
                cameraDistance = 14f * density
            }
            .shadow(
                elevation = style.shadowElevation,
                shape = shape,
                ambientColor = style.shadowAmbient,
                spotColor = style.shadowSpot,
            )
            .border(width = style.borderWidth, color = style.borderColor, shape = shape)
            .background(style.cardGradient, shape),
    ) {
        BevelHighlight(brush = style.bevelHighlight)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                NodeHeader(node = node, nodeColor = nodeColor)

                Spacer(modifier = Modifier.height(6.dp))

                NodeFooter(isCreated = node.isCreated)
            }
        }
    }
}

@Composable
private fun BevelHighlight(brush: androidx.compose.ui.graphics.Brush) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(3.dp)
            .background(brush),
    )
}