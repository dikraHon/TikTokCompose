package com.app.tiktokcompose.feature.daggervisualizer.components

import androidx.compose.foundation.layout.Column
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
fun Level0RootSection(
    nodes: List<GraphNode>,
    onNodeClick: (GraphNode) -> Unit,
    modifier: Modifier = Modifier
) {
    val rootComponent = nodes.firstOrNull { it.type == NodeType.COMPONENT } ?: return

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TreeLevelHeader(
            levelTitle = "Level 0: Dagger 2 Central Root Component",
            levelColor = DaggerColors.AccentCyan
        )
        Spacer(modifier = Modifier.height(8.dp))
        MiniNodeCard(
            node = rootComponent,
            staggeredIndex = 0,
            onNodeClick = onNodeClick
        )
    }
}