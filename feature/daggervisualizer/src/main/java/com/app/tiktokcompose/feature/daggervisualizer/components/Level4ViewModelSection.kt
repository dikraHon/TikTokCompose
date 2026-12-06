package com.app.tiktokcompose.feature.daggervisualizer.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.feature.daggervisualizer.components.mininode.MiniNodeCard
import com.app.tiktokcompose.feature.daggervisualizer.graph.GraphNode
import com.app.tiktokcompose.feature.daggervisualizer.graph.NodeType

@Composable
fun Level4ViewModelSection(
    nodes: List<GraphNode>,
    onNodeClick: (GraphNode) -> Unit,
    modifier: Modifier = Modifier
) {
    val viewModelNodes = nodes.filter { node ->
        node.type == NodeType.INJECTED_TARGET ||
        node.id == "viewmodel" ||
        node.id.startsWith("viewmodel_") ||
        node.name.endsWith("ViewModel")
    }

    if (viewModelNodes.isEmpty()) return

    Column(modifier = modifier.fillMaxWidth()) {
        TreeLevelHeader(
            levelTitle = "Level 4: UI ViewModel Target Injection (${viewModelNodes.size})",
            levelColor = DaggerColors.AccentPurple
        )
        Spacer(modifier = Modifier.height(12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            val chunked = viewModelNodes.chunked(2)
            chunked.forEachIndexed { rowIdx, rowNodes ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    rowNodes.forEachIndexed { colIdx, node ->
                        MiniNodeCard(
                            node = node,
                            staggeredIndex = 14 + rowIdx * 2 + colIdx,
                            onNodeClick = onNodeClick
                        )
                    }
                }
            }
        }
    }
}