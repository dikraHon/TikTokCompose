package com.app.tiktokcompose.feature.daggervisualizer.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.feature.daggervisualizer.components.mininode.MiniNodeCard
import com.app.tiktokcompose.feature.daggervisualizer.graph.GraphNode
import com.app.tiktokcompose.feature.daggervisualizer.graph.NodeType

@Composable
fun Level2ProvidersSection(
    nodes: List<GraphNode>,
    onNodeClick: (GraphNode) -> Unit,
    modifier: Modifier = Modifier
) {
    val providers = nodes.filter {
        it.type == NodeType.QUALIFIER || (it.type == NodeType.SINGLETON_INSTANCE && it.id in listOf("okhttp", "retrofit", "api_service"))
    }

    Column(modifier = modifier.fillMaxWidth()) {
        TreeLevelHeader(
            levelTitle = "Level 2: Network Providers & Singletons (@Singleton)",
            levelColor = DaggerColors.AccentNeon
        )
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                modifier = Modifier.fillMaxWidth()
            ) {
                providers.take(2).forEachIndexed { idx, node ->
                    MiniNodeCard(
                        node = node,
                        staggeredIndex = 4 + idx,
                        onNodeClick = onNodeClick
                    )
                }
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                modifier = Modifier.fillMaxWidth()
            ) {
                providers.drop(2).take(2).forEachIndexed { idx, node ->
                    MiniNodeCard(
                        node = node,
                        staggeredIndex = 6 + idx,
                        onNodeClick = onNodeClick
                    )
                }
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                modifier = Modifier.fillMaxWidth()
            ) {
                providers.drop(4).forEachIndexed { idx, node ->
                    MiniNodeCard(
                        node = node,
                        staggeredIndex = 8 + idx,
                        onNodeClick = onNodeClick
                    )
                }
            }
        }
    }
}