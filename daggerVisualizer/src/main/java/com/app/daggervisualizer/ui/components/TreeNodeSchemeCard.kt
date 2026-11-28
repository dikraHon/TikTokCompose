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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
fun TreeNodeSchemeCard(
    node: GraphNode,
    providesTo: String,
    receivesFrom: String,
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

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onNodeClick(node) }
            .border(
                width = if (node.isHighlighted) 2.dp else 1.dp,
                color = if (node.isHighlighted) DaggerColors.AccentNeon else if (node.isCreated) nodeColor.copy(alpha = 0.5f) else DaggerColors.BorderDark,
                shape = RoundedCornerShape(16.dp)
            ),
        colors = CardDefaults.cardColors(
            containerColor = if (node.isHighlighted) Color(0xFF0F291E) else DaggerColors.DarkContainer
        ),
        shape = RoundedCornerShape(16.dp)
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
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(nodeColor.copy(alpha = 0.2f))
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
                        fontSize = 20.sp
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = node.name,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            fontSize = 16.sp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = node.annotation,
                            fontSize = 10.sp,
                            color = nodeColor,
                            fontFamily = FontFamily.Monospace,
                            modifier = Modifier
                                .background(nodeColor.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))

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

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DaggerColors.DarkCardBg, RoundedCornerShape(10.dp))
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                if (receivesFrom.isNotEmpty()) {
                    Text(
                        text = "⬅️ Зависит от: $receivesFrom",
                        fontSize = 11.sp,
                        color = DaggerColors.AccentAmber,
                        fontFamily = FontFamily.Monospace
                    )
                }
                if (providesTo.isNotEmpty()) {
                    Text(
                        text = "➡️ Поставляет в: $providesTo",
                        fontSize = 11.sp,
                        color = DaggerColors.AccentNeon,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { onNodeClick(node) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DaggerColors.DarkCardBg,
                        contentColor = DaggerColors.AccentCyan
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.height(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "📖 Описание и код Dagger", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }

                Text(
                    text = if (node.createdAddress.isNotEmpty()) "Ref: ${node.createdAddress}" else "Pending",
                    fontSize = 11.sp,
                    color = if (node.createdAddress.isNotEmpty()) DaggerColors.AccentNeon else DaggerColors.AccentOrange,
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}
