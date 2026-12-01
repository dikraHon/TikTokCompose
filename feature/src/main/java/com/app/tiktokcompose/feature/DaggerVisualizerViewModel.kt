package com.app.tiktokcompose.feature

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.tiktokcompose.domain.model.MovieCollectionDto
import com.app.tiktokcompose.domain.model.MovieDto
import com.app.tiktokcompose.domain.model.TokenInfoResponse
import com.app.tiktokcompose.domain.usecase.GetMovieCollectionsUseCase
import com.app.tiktokcompose.domain.usecase.GetMoviesUseCase
import com.app.tiktokcompose.domain.usecase.GetTokenInfoUseCase
import com.app.tiktokcompose.domain.usecase.SearchMoviesUseCase
import com.app.tiktokcompose.feature.graph.DaggerGraphTracker
import com.app.tiktokcompose.feature.graph.GraphNode
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

class DaggerVisualizerViewModel @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase,
    private val searchMoviesUseCase: SearchMoviesUseCase,
    private val getTokenInfoUseCase: GetTokenInfoUseCase,
    private val getMovieCollectionsUseCase: GetMovieCollectionsUseCase
) : ViewModel() {

    enum class MainTab {
        MOVIES, COLLECTIONS
    }

    var selectedTab by mutableStateOf(MainTab.MOVIES)
        private set

    var selectedCategory by mutableStateOf<String?>(null)
        private set

    var collections by mutableStateOf<List<MovieCollectionDto>>(emptyList())
        private set

    var movies by mutableStateOf<List<MovieDto>>(emptyList())
        private set

    var searchQuery by mutableStateOf("")
        private set

    var tokenInfo by mutableStateOf<TokenInfoResponse?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var activeNodeId by mutableStateOf<String?>(null)
        private set

    var isSimulatingGraph by mutableStateOf(false)
        private set

    var componentMemoryAddress by mutableStateOf("")
        private set

    var repositoryMemoryAddress by mutableStateOf("")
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
            repositoryMemoryAddress = "0x${Integer.toHexString(getMoviesUseCase.hashCode())}"

            DaggerGraphTracker.log(
                title = "Injection & ViewModelFactory Complete",
                detail = "GetMoviesUseCase, SearchMoviesUseCase & GetMovieCollectionsUseCase successfully injected via DaggerViewModelFactory into ViewModel" +
                        " (@0x${Integer.toHexString(hashCode())})",
                codeSnippet = "@Inject constructor(private val getMoviesUseCase: GetMoviesUseCase, private val getMovieCollectionsUseCase: GetMovieCollectionsUseCase)"
            )

            updateNodeState("component", true, componentMemoryAddress)
            updateNodeState("net_module", true, "")
            updateNodeState("repo_module", true, "")
            updateNodeState("usecase_module", true, "")
            updateNodeState("api_key", true, "NKV70XT...")
            updateNodeState("base_url", true, "api.poiskkino.dev")
            updateNodeState("repository", true, repositoryMemoryAddress)
            updateNodeState("use_case", true, repositoryMemoryAddress)
            updateNodeState(
                id = "viewmodel",
                isCreated = true,
                address = "0x${Integer.toHexString(this@DaggerVisualizerViewModel.hashCode())}"
            )

            fetchMovies()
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

    fun setTab(tab: MainTab) {
        selectedTab = tab
        if (tab == MainTab.COLLECTIONS && collections.isEmpty()) {
            fetchCollections()
        } else if (tab == MainTab.MOVIES && movies.isEmpty()) {
            fetchMovies()
        }
    }

    fun onCategoryChange(category: String?) {
        selectedCategory = category
        if (selectedTab == MainTab.COLLECTIONS) {
            fetchCollections()
        } else {
            fetchMovies()
        }
    }

    fun onSearchQueryChange(newQuery: String) {
        searchQuery = newQuery
        if (selectedTab == MainTab.MOVIES) {
            if (newQuery.isBlank()) {
                fetchMovies()
            } else {
                searchMovies(newQuery)
            }
        }
    }

    fun searchMovies(query: String) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val list = searchMoviesUseCase(query = query, page = 1)
                movies = list
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Search failed"
            } finally {
                isLoading = false
            }
        }
    }

    fun fetchCollections() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = getMovieCollectionsUseCase(category = selectedCategory, limit = 12)
                collections = response.docs
                try {
                    tokenInfo = getTokenInfoUseCase()
                } catch (_: Exception) {
                }
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Failed to load collections"
            } finally {
                isLoading = false
            }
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

    fun fetchMovies() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val list = getMoviesUseCase(page = 1)
                movies = list
                try {
                    tokenInfo = getTokenInfoUseCase()
                } catch (_: Exception) {
                }
            } catch (e: Exception) {
                errorMessage = e.localizedMessage ?: "Failed to load movies"
            } finally {
                isLoading = false
            }
        }
    }
}
