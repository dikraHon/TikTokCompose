package com.app.daggervisualizer.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.app.daggervisualizer.di.GraphNode
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun Level4ViewModelSection(
    nodes: List<GraphNode>,
    onNodeClick: (GraphNode) -> Unit,
    modifier: Modifier = Modifier
) {
    val targetNode = nodes.find { it.id == "viewmodel" } ?: return

    Column(modifier = modifier.fillMaxWidth()) {
        TreeLevelHeader(
            levelTitle = "Level 4: UI ViewModel Target Injection",
            levelColor = DaggerColors.AccentPurple
        )
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            MiniNodeCard(node = targetNode, onNodeClick = onNodeClick)
        }
    }
}
