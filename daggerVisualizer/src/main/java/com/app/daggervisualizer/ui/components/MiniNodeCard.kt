package com.app.daggervisualizer.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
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

    // Animated scale when node is active or created
    val animatedScale by animateFloatAsState(
        targetValue = if (node.isHighlighted) 1.05f else 1.0f,
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
        label = "CardScale"
    )

    // Infinite pulsing glow transition when active
    val infiniteTransition = rememberInfiniteTransition(label = "GlowPulse")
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
        nodeColor.copy(alpha = 0.8f)
    } else {
        DaggerColors.BorderDark
    }

    val borderWidth = if (node.isHighlighted) 2.5.dp else 1.dp

    val cardGradient = Brush.verticalGradient(
        colors = listOf(
            if (node.isHighlighted) Color(0xFF163828) else Color(0xFF243347),
            if (node.isHighlighted) Color(0xFF0F291E) else Color(0xFF131D2D)
        )
    )

    Card(
        modifier = modifier
            .width(280.dp)
            .height(130.dp)
            .graphicsLayer {
                scaleX = animatedScale
                scaleY = animatedScale
            }
            .clickable { onNodeClick(node) }
            .border(
                width = borderWidth,
                color = borderColor,
                shape = RoundedCornerShape(14.dp)
            ),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = if (node.isHighlighted) 10.dp else 4.dp),
        shape = RoundedCornerShape(14.dp)
    ) {
        Box(
            modifier = Modifier
                .background(cardGradient)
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
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(nodeColor.copy(alpha = 0.25f))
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
                            fontSize = 15.sp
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
                            modifier = Modifier.size(18.dp)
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
                            .background(Color(0xFF0F172A), RoundedCornerShape(6.dp))
                            .border(1.dp, DaggerColors.AccentCyan.copy(alpha = 0.5f), RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 3.dp)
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
                                shape = RoundedCornerShape(6.dp)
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
