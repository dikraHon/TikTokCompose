package com.app.tiktokcompose.feature.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.feature.DaggerVisualizerViewModel
import com.app.tiktokcompose.feature.components.InteractiveMapView
import com.app.tiktokcompose.feature.components.TreeSchemeTopBar
import com.app.tiktokcompose.feature.graph.GraphNode

@Composable
fun DaggerTreeSchemeScreen(
    viewModel: DaggerVisualizerViewModel,
    onBackToMovies: () -> Unit,
    onNodeClick: (GraphNode) -> Unit
) {
    val darkBg = DaggerColors.DarkBg

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(darkBg)
            .padding(top = 50.dp, bottom = 50.dp)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TreeSchemeTopBar(
                injectedCount = viewModel.graphNodes.count { node -> node.isCreated },
                totalCount = viewModel.graphNodes.size,
                onBackToMovies = onBackToMovies
            )

            InteractiveMapView(
                graphNodes = viewModel.graphNodes,
                isSimulating = viewModel.isSimulatingGraph,
                onRunSimulation = { viewModel.simulateDependencyResolution() },
                onNodeClick = onNodeClick
            )
        }
    }
}
