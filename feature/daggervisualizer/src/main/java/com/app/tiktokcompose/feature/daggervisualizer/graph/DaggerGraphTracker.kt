package com.app.tiktokcompose.feature.daggervisualizer.graph

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class NodeType {
    COMPONENT,
    MODULE,
    QUALIFIER,
    SINGLETON_INSTANCE,
    FACTORY,
    INJECTED_TARGET
}

data class GraphNode(
    val id: String,
    val name: String,
    val type: NodeType,
    val annotation: String,
    val description: String,
    val detailedExplanation: String = "",
    val generatedCodeSnippet: String = "",
    val createdAddress: String = "",
    val dependencies: List<String> = emptyList(),
    val isCreated: Boolean = false,
    val isHighlighted: Boolean = false
)

data class DaggerLogEntry(
    val timestamp: String,
    val step: Int,
    val title: String,
    val detail: String,
    val codeSnippet: String = ""
)

object DaggerGraphTracker {
    val logs = mutableStateListOf<DaggerLogEntry>()
    val currentStep = mutableStateOf(0)
    val registeredNodes = mutableStateListOf<GraphNode>()

    private val timeFormat = SimpleDateFormat("HH:mm:ss.SSS", Locale.US)

    fun registerNode(node: GraphNode) {
        val existingIndex = registeredNodes.indexOfFirst { it.id == node.id }
        if (existingIndex != -1) {
            registeredNodes[existingIndex] = node
        } else {
            registeredNodes.add(node)
        }
    }

    fun log(title: String, detail: String, codeSnippet: String = "") {
        val entry = DaggerLogEntry(
            timestamp = timeFormat.format(Date()),
            step = logs.size + 1,
            title = title,
            detail = detail,
            codeSnippet = codeSnippet
        )
        logs.add(0, entry)
    }

    fun clear() {
        logs.clear()
        currentStep.value = 0
    }

    fun getAllNodes(): List<GraphNode> {
        val initial = getInitialGraphNodes()
        val initialIds = initial.map { it.id }.toSet()
        val custom = registeredNodes.filter { it.id !in initialIds }
        return initial + custom
    }

    fun getInitialGraphNodes(): List<GraphNode> {
        return listOf(
            GraphNode(
                id = "component",
                name = "KinoComponent",
                type = NodeType.COMPONENT,
                annotation = "@Component(modules = [NetworkModule, RepositoryModule, UseCaseModule])",
                description = "Central Dagger 2 Dependency Injection Graph container.",
                detailedExplanation = "The central dependency container. At compile time, Dagger processes this interface and generates the DaggerKinoComponent Java class. It creates provider factories for singletons and wires up all dependencies.",
                generatedCodeSnippet = """
                    public final class DaggerKinoComponent implements KinoComponent {
                      private Provider<OkHttpClient> provideOkHttpClientProvider;
                      private Provider<Retrofit> provideRetrofitProvider;
                      private Provider<MovieApiService> provideMovieApiServiceProvider;
                      private Provider<GetMoviesUseCase> provideGetMoviesUseCaseProvider;

                      public static Builder builder() { return new Builder(); }
                    }
                """.trimIndent(),
                dependencies = listOf("net_module", "repo_module", "usecase_module")
            ),
            GraphNode(
                id = "net_module",
                name = "NetworkModule",
                type = NodeType.MODULE,
                annotation = "@Module",
                description = "Network configuration module. Provides OkHttpClient, Retrofit, and MovieApiService.",
                detailedExplanation = "The @Module annotation tells Dagger where to look for factory methods. In NetworkModule we declare @Provides methods for OkHttpClient, Retrofit, and MovieApiService.",
                generatedCodeSnippet = """
                    @Module
                    class NetworkModule {
                        @Provides @Singleton @BaseUrl
                        fun provideBaseUrl(): String = "https://api.poiskkino.dev/"

                        @Provides @Singleton
                        fun provideOkHttpClient(@ApiKey key: String): OkHttpClient = ...
                    }
                """.trimIndent(),
                dependencies = listOf("api_key", "base_url", "okhttp", "retrofit", "api_service")
            ),
            GraphNode(
                id = "api_key",
                name = "@ApiKey apiKey",
                type = NodeType.QUALIFIER,
                annotation = "@Provides @ApiKey",
                description = "Qualifier token for X-API-KEY header authorization.",
                detailedExplanation = "Custom @Qualifier annotation. Prevents type ambiguity when multiple String objects exist in the graph by binding specifically to the API secret key.",
                generatedCodeSnippet = """
                    @Qualifier
                    @Retention(AnnotationRetention.RUNTIME)
                    annotation class ApiKey
                """.trimIndent()
            ),
            GraphNode(
                id = "base_url",
                name = "@BaseUrl baseUrl",
                type = NodeType.QUALIFIER,
                annotation = "@Provides @BaseUrl",
                description = "Qualifier for Base API URL (https://api.poiskkino.dev/).",
                detailedExplanation = "The @BaseUrl qualifier ensures that Retrofit receives the exact Base API URL string rather than any arbitrary String dependency.",
                generatedCodeSnippet = """
                    @Qualifier
                    @Retention(AnnotationRetention.RUNTIME)
                    annotation class BaseUrl
                """.trimIndent()
            ),
            GraphNode(
                id = "okhttp",
                name = "OkHttpClient",
                type = NodeType.SINGLETON_INSTANCE,
                annotation = "@Provides @Singleton",
                description = "Singleton HTTP client with X-API-KEY interceptor.",
                detailedExplanation = "OkHttpClient instance. Marked as @Singleton so Dagger wraps it in DoubleCheck.provider(...) for thread-safe lazy caching.",
                generatedCodeSnippet = """
                    this.provideOkHttpClientProvider = DoubleCheck.provider(
                        NetworkModule_ProvideOkHttpClientFactory.create(
                            networkModuleParam, apiKeyProvider
                        )
                    );
                """.trimIndent(),
                dependencies = listOf("api_key")
            ),
            GraphNode(
                id = "retrofit",
                name = "Retrofit",
                type = NodeType.SINGLETON_INSTANCE,
                annotation = "@Provides @Singleton",
                description = "Singleton Retrofit instance with GsonConverterFactory and OkHttpClient.",
                detailedExplanation = "Retrofit client instance. Injects @BaseUrl and OkHttpClient configured in NetworkModule and attaches GsonConverterFactory.",
                generatedCodeSnippet = """
                    this.provideRetrofitProvider = DoubleCheck.provider(
                        NetworkModule_ProvideRetrofitFactory.create(
                            networkModuleParam, baseUrlProvider, provideOkHttpClientProvider
                        )
                    );
                """.trimIndent(),
                dependencies = listOf("base_url", "okhttp")
            ),
            GraphNode(
                id = "api_service",
                name = "MovieApiService",
                type = NodeType.SINGLETON_INSTANCE,
                annotation = "@Provides @Singleton",
                description = "Movie API proxy interface (retrofit.create(MovieApiService::class.java)).",
                detailedExplanation = "Movie REST API interface. Retrofit generates a dynamic proxy implementation with getMovies() and getTokenInfo().",
                generatedCodeSnippet = """
                    this.provideMovieApiServiceProvider = DoubleCheck.provider(
                        NetworkModule_ProvideMovieApiServiceFactory.create(
                            networkModuleParam, provideRetrofitProvider
                        )
                    );
                """.trimIndent(),
                dependencies = listOf("retrofit")
            ),
            GraphNode(
                id = "repo_module",
                name = "RepositoryModule",
                type = NodeType.MODULE,
                annotation = "@Module",
                description = "Module binding MovieRepository interface to MovieRepositoryImpl.",
                detailedExplanation = "Dagger repository module. Binds the MovieRepository interface to the concrete MovieRepositoryImpl class.",
                generatedCodeSnippet = """
                    @Module
                    class RepositoryModule {
                        @Provides @Singleton
                        fun provideMovieRepository(apiService: MovieApiService): MovieRepository {
                            return MovieRepositoryImpl(apiService)
                        }
                    }
                """.trimIndent(),
                dependencies = listOf("repository")
            ),
            GraphNode(
                id = "repository",
                name = "MovieRepository",
                type = NodeType.SINGLETON_INSTANCE,
                annotation = "@Provides @Singleton",
                description = "MovieRepositoryImpl data repository with injected MovieApiService.",
                detailedExplanation = "MovieRepositoryImpl data layer class. Receives MovieApiService via @Inject constructor and encapsulates network fetch logic.",
                generatedCodeSnippet = """
                    class MovieRepositoryImpl @Inject constructor(
                        private val apiService: MovieApiService
                    ) : MovieRepository
                """.trimIndent(),
                dependencies = listOf("api_service")
            ),
            GraphNode(
                id = "usecase_module",
                name = "UseCaseModule",
                type = NodeType.MODULE,
                annotation = "@Module",
                description = "Clean Architecture Domain layer module. Binds GetMoviesUseCase.",
                detailedExplanation = "Domain layer Dagger module. Binds GetMoviesUseCase and GetTokenInfoUseCase interfaces to their implementations using @Binds.",
                generatedCodeSnippet = """
                    @Module
                    abstract class UseCaseModule {
                        @Binds @Singleton
                        abstract fun bindGetMoviesUseCase(impl: GetMoviesUseCaseImpl): GetMoviesUseCase
                    }
                """.trimIndent(),
                dependencies = listOf("use_case")
            ),
            GraphNode(
                id = "use_case",
                name = "GetMoviesUseCase",
                type = NodeType.SINGLETON_INSTANCE,
                annotation = "@Binds / @Inject constructor",
                description = "Use Case for fetching movie lists (GetMoviesUseCaseImpl).",
                detailedExplanation = "Clean Architecture Domain Use Case. Injects MovieRepository via @Inject constructor and is called by the ViewModel via DaggerViewModelFactory.",
                generatedCodeSnippet = """
                    class GetMoviesUseCaseImpl @Inject constructor(
                        private val movieRepository: MovieRepository
                    ) : GetMoviesUseCase
                """.trimIndent(),
                dependencies = listOf("repository")
            ),
            GraphNode(
                id = "viewmodel",
                name = "MoviesViewModel",
                type = NodeType.INJECTED_TARGET,
                annotation = "@Inject constructor(useCases)",
                description = "UI ViewModel initialized via DaggerViewModelFactory.",
                detailedExplanation = "Target UI ViewModel class. Initialized via DaggerViewModelFactory, which injects GetMoviesUseCase and GetTokenInfoUseCase into the constructor.",
                generatedCodeSnippet = """
                    class DaggerViewModelFactory @Inject constructor(
                        private val getMoviesUseCase: GetMoviesUseCase
                    ) : ViewModelProvider.Factory
                """.trimIndent(),
                dependencies = listOf("use_case")
            )
        )
    }
}
