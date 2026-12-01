package com.app.daggervisualizer.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.daggervisualizer.di.GraphNode
import com.app.daggervisualizer.di.NodeType
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun MiniNodeCard(
    node: GraphNode,
    modifier: Modifier = Modifier,
    onNodeClick: (GraphNode) -> Unit
) {
    val nodeColor = when (node.type) {
        NodeType.COMPONENT -> DaggerColors.AccentOrange
        NodeType.MODULE -> DaggerColors.AccentBlue
        NodeType.QUALIFIER -> DaggerColors.AccentYellow
        NodeType.SINGLETON_INSTANCE -> DaggerColors.AccentNeon
        NodeType.FACTORY -> DaggerColors.AccentCyan
        NodeType.INJECTED_TARGET -> DaggerColors.AccentPurple
    }

    val density = LocalDensity.current.density

    // 3D Animated Scale & Tilt
    val animatedScale by animateFloatAsState(
        targetValue = if (node.isHighlighted) 1.06f else 1.0f,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
        label = "VolumetricScale"
    )

    val animatedRotationX by animateFloatAsState(
        targetValue = if (node.isHighlighted) 6f else 2f,
        animationSpec = tween(durationMillis = 300),
        label = "3DRotationX"
    )

    val animatedRotationY by animateFloatAsState(
        targetValue = if (node.isHighlighted) -6f else -2f,
        animationSpec = tween(durationMillis = 300),
        label = "3DRotationY"
    )

    // Continuous 3D Floating Float Y Animation
    val infiniteTransition = rememberInfiniteTransition(label = "3DFloating")
    val floatY by infiniteTransition.animateFloat(
        initialValue = -2f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "FloatY"
    )

    val pulseBorderColor by infiniteTransition.animateColor(
        initialValue = DaggerColors.AccentNeon,
        targetValue = DaggerColors.AccentCyan,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "PulseBorderColor"
    )

    val borderColor = if (node.isHighlighted) {
        pulseBorderColor
    } else if (node.isCreated) {
        nodeColor.copy(alpha = 0.85f)
    } else {
        DaggerColors.BorderDark
    }

    val borderWidth = if (node.isHighlighted) 3.dp else 1.5.dp

    // Volumetric 3D Glass Gradient Background
    val cardGradient = Brush.verticalGradient(
        colors = listOf(
            if (node.isHighlighted) Color(0xFF1E4632) else Color(0xFF2B3A52),
            if (node.isHighlighted) Color(0xFF123122) else Color(0xFF182232),
            if (node.isHighlighted) Color(0xFF0C2016) else Color(0xFF0E1522)
        )
    )

    // Volumetric 3D Bevel Top Highlight
    val bevelHighlight = Brush.verticalGradient(
        colors = listOf(
            Color.White.copy(alpha = if (node.isHighlighted) 0.45f else 0.2f),
            Color.Transparent
        )
    )

    Box(
        modifier = modifier
            .width(280.dp)
            .height(130.dp)
            .graphicsLayer {
                scaleX = animatedScale
                scaleY = animatedScale
                rotationX = animatedRotationX
                rotationY = animatedRotationY
                translationY = if (node.isHighlighted || node.isCreated) floatY else 0f
                cameraDistance = 14f * density
            }
            .shadow(
                elevation = if (node.isHighlighted) 16.dp else 8.dp,
                shape = RoundedCornerShape(16.dp),
                ambientColor = if (node.isHighlighted) DaggerColors.AccentNeon else Color.Black,
                spotColor = if (node.isHighlighted) DaggerColors.AccentCyan else Color.Black
            )
            .clickable { onNodeClick(node) }
            .border(
                width = borderWidth,
                color = borderColor,
                shape = RoundedCornerShape(16.dp)
            )
            .background(cardGradient, RoundedCornerShape(16.dp))
    ) {
        // Top 3D Bevel Edge
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .background(bevelHighlight)
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top Row: Node Type Icon + Node Name & Annotation + Checkmark
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(nodeColor.copy(alpha = 0.4f), nodeColor.copy(alpha = 0.15f))
                                )
                            )
                            .border(1.5.dp, nodeColor, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = when (node.type) {
                                NodeType.COMPONENT -> "🚀"
                                NodeType.MODULE -> "📦"
                                NodeType.QUALIFIER -> "🔑"
                                NodeType.SINGLETON_INSTANCE -> "🔁"
                                NodeType.FACTORY -> "🏭"
                                NodeType.INJECTED_TARGET -> "🎯"
                            },
                            fontSize = 16.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = node.name,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            fontSize = 13.5.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(1.dp))
                        Text(
                            text = node.annotation,
                            fontSize = 10.sp,
                            color = nodeColor,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    AnimatedVisibility(
                        visible = node.isCreated,
                        enter = scaleIn(animationSpec = tween(400)),
                        exit = scaleOut()
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Injected",
                            tint = DaggerColors.AccentNeon,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Node Description
                Text(
                    text = node.description,
                    fontSize = 10.5.sp,
                    color = Color.LightGray,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 14.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                // Bottom Section: Details Button & Status Chip
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .background(Color(0xFF0F172A), RoundedCornerShape(8.dp))
                            .border(1.dp, DaggerColors.AccentCyan.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
                            .padding(horizontal = 7.dp, vertical = 3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = DaggerColors.AccentCyan,
                            modifier = Modifier.size(11.dp)
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = "Details",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = DaggerColors.AccentCyan
                        )
                    }

                    Box(
                        modifier = Modifier
                            .background(
                                color = if (node.isCreated) DaggerColors.AccentNeon else DaggerColors.AccentOrange,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = if (node.isCreated) "⚡ INJECTED" else "⏳ PENDING",
                            fontSize = 9.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            fontFamily = FontFamily.Monospace,
                            color = Color.Black,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        }
    }
}
