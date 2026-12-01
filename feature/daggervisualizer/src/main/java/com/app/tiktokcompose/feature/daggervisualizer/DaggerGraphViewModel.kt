package com.app.tiktokcompose.feature.daggervisualizer

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.tiktokcompose.feature.daggervisualizer.graph.DaggerGraphTracker
import com.app.tiktokcompose.feature.daggervisualizer.graph.GraphNode
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

class DaggerGraphViewModel @Inject constructor() : ViewModel() {

    var activeNodeId by mutableStateOf<String?>(null)
        private set

    var isSimulatingGraph by mutableStateOf(false)
        private set

    var componentMemoryAddress by mutableStateOf("")
        private set

    val graphNodes = mutableStateListOf<GraphNode>()

    init {
        resetGraphState()
        initDaggerGraph()
    }

    fun initDaggerGraph() {
        viewModelScope.launch {
            DaggerGraphTracker.log(
                title = "TikTokApplication.kinoComponent",
                detail = "Initialised Dagger 2 KinoComponent via Application & ViewModelProvider.Factory",
                codeSnippet = "val component = (context.applicationContext as TikTokApplication).kinoComponent"
            )

            componentMemoryAddress = "0x${Integer.toHexString(hashCode())}"

            DaggerGraphTracker.log(
                title = "Dagger Graph Initialized",
                detail = "Graph nodes ready for visualization",
                codeSnippet = "@Component interface KinoComponent"
            )

            updateNodeState("component", true, componentMemoryAddress)
            updateNodeState("net_module", true, "")
            updateNodeState("repo_module", true, "")
            updateNodeState("usecase_module", true, "")
            updateNodeState("api_key", true, "NKV70XT...")
            updateNodeState("base_url", true, "api.poiskkino.dev")
            updateNodeState("repository", true, "0x${Integer.toHexString(hashCode())}")
            updateNodeState("use_case", true, "0x${Integer.toHexString(hashCode())}")
            updateNodeState(
                id = "viewmodel",
                isCreated = true,
                address = "0x${Integer.toHexString(this@DaggerGraphViewModel.hashCode())}"
            )
        }
    }

    private fun resetGraphState() {
        graphNodes.clear()
        graphNodes.addAll(DaggerGraphTracker.getInitialGraphNodes())
    }

    private fun updateNodeState(id: String, isCreated: Boolean, address: String) {
        val index = graphNodes.indexOfFirst { it.id == id }
        if (index != -1) {
            val oldNode = graphNodes[index]
            graphNodes[index] = oldNode.copy(
                isCreated = isCreated,
                createdAddress = address
            )
        }
    }

    fun simulateDependencyResolution() {
        if (isSimulatingGraph) return
        viewModelScope.launch {
            isSimulatingGraph = true
            resetGraphState()
            DaggerGraphTracker.clear()

            val sequence = listOf(
                "component" to "1. DaggerKinoComponent initialized in TikTokApplication",
                "api_key" to "2. Resolving @ApiKey qualifier parameter",
                "base_url" to "3. Resolving @BaseUrl qualifier parameter",
                "okhttp" to "4. Instantiating OkHttpClient (@Singleton)",
                "retrofit" to "5. Building Retrofit instance with ConverterFactory",
                "api_service" to "6. Generating Retrofit Proxy for MovieApiService",
                "repo_module" to "7. Binding MovieRepositoryImpl in RepositoryModule",
                "repository" to "8. Creating MovieRepositoryImpl",
                "usecase_module" to "9. Binding GetMoviesUseCase & GetMovieCollectionsUseCase in UseCaseModule",
                "use_case" to "10. Instantiating UseCaseImpls",
                "viewmodel" to "11. Injecting ViewModel via DaggerViewModelFactory"
            )

            for ((nodeId, desc) in sequence) {
                activeNodeId = nodeId
                val nodeIndex = graphNodes.indexOfFirst { it.id == nodeId }
                if (nodeIndex != -1) {
                    graphNodes[nodeIndex] = graphNodes[nodeIndex].copy(isHighlighted = true)
                }

                DaggerGraphTracker.log(
                    title = "Resolving Dependency",
                    detail = desc
                )

                delay(800.milliseconds)

                if (nodeIndex != -1) {
                    graphNodes[nodeIndex] = graphNodes[nodeIndex].copy(
                        isHighlighted = false,
                        isCreated = true
                    )
                }
            }

            activeNodeId = null
            isSimulatingGraph = false
        }
    }
}
