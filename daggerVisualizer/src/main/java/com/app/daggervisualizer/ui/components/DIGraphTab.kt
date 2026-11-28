package com.app.daggervisualizer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.app.daggervisualizer.di.GraphNode
import com.app.daggervisualizer.ui.DaggerVisualizerViewModel
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun DIGraphTab(
    viewModel: DaggerVisualizerViewModel,
    isWide: Boolean,
    screenPadding: Dp,
    onNodeClick: (GraphNode) -> Unit
) {
    var selectedNode by remember { mutableStateOf<GraphNode?>(null) }
    val accentNeon = DaggerColors.AccentNeon
    val accentCyan = DaggerColors.AccentCyan

    val handleNodeSelect = { node: GraphNode ->
        selectedNode = node
        onNodeClick(node)
    }

    if (isWide) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(screenPadding),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .weight(1.2f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ControlBarCard(viewModel = viewModel, accentNeon = accentNeon)

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkCanvasBg),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, DaggerColors.DarkContainer)
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        AnimatedGraphCanvas(
                            nodes = viewModel.graphNodes,
                            activeNodeId = viewModel.activeNodeId,
                            onNodeClick = handleNodeSelect
                        )
                    }
                }
            }

            Card(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
                shape = RoundedCornerShape(16.dp)
            ) {
                LogsAndDetailsContent(
                    selectedNode = selectedNode,
                    onCloseNode = { selectedNode = null },
                    onExpandFullScreen = { selectedNode?.let(onNodeClick) },
                    accentCyan = accentCyan,
                    accentNeon = accentNeon
                )
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(screenPadding),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ControlBarCard(viewModel = viewModel, accentNeon = accentNeon)

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1.2f),
                colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkCanvasBg),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, DaggerColors.DarkContainer)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    AnimatedGraphCanvas(
                        nodes = viewModel.graphNodes,
                        activeNodeId = viewModel.activeNodeId,
                        onNodeClick = handleNodeSelect
                    )
                }
            }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
                shape = RoundedCornerShape(16.dp)
            ) {
                LogsAndDetailsContent(
                    selectedNode = selectedNode,
                    onCloseNode = { selectedNode = null },
                    onExpandFullScreen = { selectedNode?.let(onNodeClick) },
                    accentCyan = accentCyan,
                    accentNeon = accentNeon
                )
            }
        }
    }
}
