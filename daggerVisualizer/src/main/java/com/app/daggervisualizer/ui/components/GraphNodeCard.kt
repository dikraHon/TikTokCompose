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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
fun GraphNodeCard(
    node: GraphNode,
    isActive: Boolean,
    onClick: () -> Unit
) {
    val nodeColor = when (node.type) {
        NodeType.COMPONENT -> DaggerColors.AccentOrange
        NodeType.MODULE -> DaggerColors.AccentBlue
        NodeType.QUALIFIER -> DaggerColors.AccentYellow
        NodeType.SINGLETON_INSTANCE -> DaggerColors.AccentNeon
        NodeType.FACTORY -> DaggerColors.AccentCyan
        NodeType.INJECTED_TARGET -> DaggerColors.AccentPurple
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .border(
                width = if (isActive) 2.dp else 1.dp,
                color = if (isActive) DaggerColors.AccentNeon else if (node.isCreated) nodeColor.copy(alpha = 0.5f) else DaggerColors.BorderDark,
                shape = RoundedCornerShape(14.dp)
            ),
        colors = CardDefaults.cardColors(
            containerColor = if (isActive) Color(0xFF0F291E) else DaggerColors.DarkCardBg
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(nodeColor.copy(alpha = 0.2f))
                        .border(1.dp, nodeColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = when (node.type) {
                            NodeType.COMPONENT -> "⚙️"
                            NodeType.MODULE -> "📦"
                            NodeType.QUALIFIER -> "🔑"
                            NodeType.SINGLETON_INSTANCE -> "🔁"
                            NodeType.FACTORY -> "🏭"
                            NodeType.INJECTED_TARGET -> "🎯"
                        },
                        fontSize = 18.sp
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = node.name,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 15.sp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = node.annotation,
                            fontSize = 10.sp,
                            color = nodeColor,
                            fontFamily = FontFamily.Monospace,
                            modifier = Modifier
                                .background(
                                    nodeColor.copy(alpha = 0.15f),
                                    RoundedCornerShape(4.dp)
                                )
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = node.description,
                        fontSize = 12.sp,
                        color = Color.LightGray,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (node.isCreated) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Created",
                        tint = DaggerColors.AccentNeon,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (node.createdAddress.isNotEmpty()) "Ref: ${node.createdAddress}" else "Status: Pending",
                    fontSize = 11.sp,
                    color = if (node.createdAddress.isNotEmpty()) DaggerColors.AccentNeon else DaggerColors.AccentOrange,
                    fontFamily = FontFamily.Monospace
                )

                Text(
                    text = "🔍 Развернуть экран »",
                    fontSize = 11.sp,
                    color = DaggerColors.AccentCyan,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
