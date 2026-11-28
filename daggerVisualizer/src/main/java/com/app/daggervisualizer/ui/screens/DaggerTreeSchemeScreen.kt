package com.app.daggervisualizer.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.daggervisualizer.di.GraphNode
import com.app.daggervisualizer.di.NodeType
import com.app.daggervisualizer.ui.DaggerVisualizerViewModel
import com.app.daggervisualizer.ui.components.MiniNodeCard
import com.app.daggervisualizer.ui.components.TreeFlowConnector
import com.app.daggervisualizer.ui.components.TreeLevelHeader
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun DaggerTreeSchemeScreen(
    viewModel: DaggerVisualizerViewModel,
    onBackToMovies: () -> Unit,
    onNodeClick: (GraphNode) -> Unit
) {
    val darkBg = DaggerColors.DarkBg
    val accentNeon = DaggerColors.AccentNeon
    val accentCyan = DaggerColors.AccentCyan

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(darkBg)
            .padding(top = 50.dp, bottom = 50.dp)
    ) {
        val isWide = maxWidth >= 600.dp
        val screenPadding = if (isWide) 24.dp else 16.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(screenPadding)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { onBackToMovies() }
                ) {
                    IconButton(onClick = onBackToMovies) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Column {
                        Text(
                            text = "🕸️ Dagger 2 Dependency Tree",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = accentCyan
                        )
                        Text(
                            text = "Initialization Graph & Flow Directions",
                            fontSize = 11.sp,
                            color = Color.Gray
                        )
                    }
                }

                Button(
                    onClick = { viewModel.simulateDependencyResolution() },
                    enabled = !viewModel.isSimulatingGraph,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accentNeon,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.height(38.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (viewModel.isSimulatingGraph) "Building..." else "Simulate",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    TreeLevelHeader(
                        levelTitle = "Level 0: Root Application Initialization (@Component)",
                        levelColor = DaggerColors.AccentOrange
                    )
                }
                item {
                    val rootNode = viewModel.graphNodes.find { it.id == "component" }
                    rootNode?.let { node ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                MiniNodeCard(node = node, onNodeClick = onNodeClick)
                            }
                        }
                    }
                }
                item { TreeFlowConnector(label = "▼ Module Declaration & Configuration ▼") }
                item {
                    TreeLevelHeader(
                        levelTitle = "Level 1: Dagger 2 Configuration Modules (@Module)",
                        levelColor = DaggerColors.AccentBlue
                    )
                }
                item {
                    val modules = viewModel.graphNodes.filter { it.type == NodeType.MODULE }
                    Card(
                        colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            modules.forEach { node ->
                                MiniNodeCard(node = node, onNodeClick = onNodeClick)
                            }
                        }
                    }
                }
                item { TreeFlowConnector(label = "▼ Factory @Provides Methods & @Qualifier Tokens ▼") }

                item {
                    TreeLevelHeader(
                        levelTitle = "Level 2: Network Providers & Singletons (@Singleton)",
                        levelColor = accentNeon
                    )
                }
                item {
                    val providers = viewModel.graphNodes.filter {
                        it.type == NodeType.QUALIFIER || (it.type == NodeType.SINGLETON_INSTANCE && it.id in listOf("okhttp", "retrofit", "api_service"))
                    }
                    Card(
                        colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            providers.forEach { node ->
                                MiniNodeCard(node = node, onNodeClick = onNodeClick)
                            }
                        }
                    }
                }
                item { TreeFlowConnector(label = "▼ Data Layer & Clean Architecture UseCases ▼") }

                item {
                    TreeLevelHeader(
                        levelTitle = "Level 3: Repository & Domain Use Cases",
                        levelColor = DaggerColors.AccentYellow
                    )
                }
                item {
                    val domainNodes = viewModel.graphNodes.filter { it.id in listOf("repository", "use_case") }
                    Card(
                        colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            domainNodes.forEach { node ->
                                MiniNodeCard(node = node, onNodeClick = onNodeClick)
                            }
                        }
                    }
                }
                item { TreeFlowConnector(label = "▼ UI ViewModel Target Injection ▼") }

                item {
                    TreeLevelHeader(
                        levelTitle = "Level 4: UI ViewModel Target Injection",
                        levelColor = DaggerColors.AccentPurple
                    )
                }
                item {
                    val targetNode = viewModel.graphNodes.find { it.id == "viewmodel" }
                    targetNode?.let { node ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                MiniNodeCard(node = node, onNodeClick = onNodeClick)
                            }
                        }
                    }
                }
            }
        }
    }
}
