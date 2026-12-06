package com.app.tiktokcompose.feature.daggervisualizer.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
fun Level1ModulesSection(
    nodes: List<GraphNode>,
    onNodeClick: (GraphNode) -> Unit,
    modifier: Modifier = Modifier
) {
    val modules = nodes.filter { it.type == NodeType.MODULE }

    Column(modifier = modifier.fillMaxWidth()) {
        TreeLevelHeader(
            levelTitle = "Level 1: Dagger 2 Configuration Modules (@Module)",
            levelColor = DaggerColors.AccentBlue
        )
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                modifier = Modifier.fillMaxWidth()
            ) {
                modules.take(2).forEachIndexed { idx, node ->
                    MiniNodeCard(
                        node = node,
                        staggeredIndex = 1 + idx,
                        onNodeClick = onNodeClick
                    )
                }
            }
            if (modules.size > 2) {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    MiniNodeCard(
                        node = modules[2],
                        staggeredIndex = 3,
                        onNodeClick = onNodeClick
                    )
                }
            }
        }
    }
}