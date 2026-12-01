package com.app.tiktokcompose.feature.daggervisualizer.components.mininode

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.feature.daggervisualizer.components.mininode.parts.NodeDescription
import com.app.tiktokcompose.feature.daggervisualizer.components.mininode.parts.NodeFooter
import com.app.tiktokcompose.feature.daggervisualizer.components.mininode.parts.NodeHeader
import com.app.tiktokcompose.feature.daggervisualizer.graph.GraphNode

@Composable
fun MiniNodeCard(
    node: GraphNode,
    modifier: Modifier = Modifier,
    onNodeClick: (GraphNode) -> Unit,
) {
    val nodeColor = node.type.toAccentColor()
    val density = LocalDensity.current.density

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
            .width(280.dp)
            .height(130.dp)
            .graphicsLayer {
                scaleX = anims.scale
                scaleY = anims.scale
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
            .clickable { onNodeClick(node) }
            .border(width = style.borderWidth, color = style.borderColor, shape = shape)
            .background(style.cardGradient, shape),
    ) {
        BevelHighlight(brush = style.bevelHighlight)

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                NodeHeader(node = node, nodeColor = nodeColor)

                Spacer(modifier = Modifier.height(4.dp))

                NodeDescription(node = node)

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