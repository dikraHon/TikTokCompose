package com.app.tiktokcompose.feature.daggervisualizer.components.mininode.parts

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.feature.daggervisualizer.graph.GraphNode
import com.app.tiktokcompose.feature.daggervisualizer.components.mininode.toEmoji

@Composable
internal fun NodeHeader(
    node: GraphNode,
    nodeColor: Color,
    modifier: Modifier = Modifier,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth(),
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            nodeColor.copy(alpha = 0.4f),
                            nodeColor.copy(alpha = 0.15f),
                        )
                    )
                )
                .border(1.5.dp, nodeColor, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Text(text = node.type.toEmoji(), fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.width(8.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = node.name,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
                fontSize = 13.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(1.dp))
            Text(
                text = node.annotation,
                fontSize = 10.sp,
                color = nodeColor,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        AnimatedVisibility(
            visible = node.isCreated,
            enter = scaleIn(animationSpec = tween(400)),
            exit = scaleOut(),
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Injected",
                tint = DaggerColors.AccentNeon,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}