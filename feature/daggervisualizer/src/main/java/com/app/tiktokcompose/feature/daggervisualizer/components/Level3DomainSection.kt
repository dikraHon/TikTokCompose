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

@Composable
fun Level3DomainSection(
    nodes: List<GraphNode>,
    onNodeClick: (GraphNode) -> Unit,
    modifier: Modifier = Modifier
) {
    val domainNodes = nodes.filter { node ->
        node.id in listOf("repository", "use_case", "filter_repository") ||
        node.id.startsWith("use_case_") ||
        node.id.startsWith("repo_") ||
        node.name.endsWith("UseCase") ||
        node.name.endsWith("Repository") ||
        node.name.contains("UseCase")
    }

    Column(modifier = modifier.fillMaxWidth()) {
        TreeLevelHeader(
            levelTitle = "Level 3: Repository & Domain Use Cases (${domainNodes.size})",
            levelColor = DaggerColors.AccentYellow
        )
        Spacer(modifier = Modifier.height(12.dp))
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            val chunked = domainNodes.chunked(2)
            chunked.forEachIndexed { rowIdx, rowNodes ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    rowNodes.forEachIndexed { colIdx, node ->
                        MiniNodeCard(
                            node = node,
                            staggeredIndex = 10 + rowIdx * 2 + colIdx,
                            onNodeClick = onNodeClick
                        )
                    }
                }
            }
        }
    }
}