package com.app.daggervisualizer.ui.components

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

    val cardGradient = Brush.verticalGradient(
        colors = listOf(
            if (node.isHighlighted) Color(0xFF163828) else Color(0xFF243347),
            if (node.isHighlighted) Color(0xFF0F291E) else Color(0xFF131D2D)
        )
    )

    Card(
        modifier = modifier
            .clickable { onNodeClick(node) }
            .border(
                width = if (node.isHighlighted) 2.dp else 1.dp,
                color = if (node.isHighlighted) DaggerColors.AccentNeon else if (node.isCreated) nodeColor.copy(alpha = 0.6f) else DaggerColors.BorderDark,
                shape = RoundedCornerShape(14.dp)
            ),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        shape = RoundedCornerShape(14.dp)
    ) {
        Box(
            modifier = Modifier
                .background(cardGradient)
                .padding(12.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(nodeColor.copy(alpha = 0.25f))
                            .border(1.dp, nodeColor, CircleShape),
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

                    Spacer(modifier = Modifier.width(10.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = node.name,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            fontSize = 13.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = node.annotation,
                            fontSize = 9.sp,
                            color = nodeColor,
                            fontFamily = FontFamily.Monospace,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    if (node.isCreated) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Injected",
                            tint = DaggerColors.AccentNeon,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = node.description,
                    fontSize = 11.sp,
                    color = Color.LightGray,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 15.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .background(Color(0xFF0F172A), RoundedCornerShape(6.dp))
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = DaggerColors.AccentCyan,
                            modifier = Modifier.size(12.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Код и детали",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = DaggerColors.AccentCyan
                        )
                    }

                    Text(
                        text = if (node.createdAddress.isNotEmpty()) "Ref: ${node.createdAddress}" else "Pending",
                        fontSize = 9.sp,
                        color = if (node.createdAddress.isNotEmpty()) DaggerColors.AccentNeon else DaggerColors.AccentOrange,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }
    }
}
