package com.app.tiktokcompose.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.app.tiktokcompose.domain.usecase.GetMovieCollectionsUseCase
import com.app.tiktokcompose.domain.usecase.GetMoviesUseCase
import com.app.tiktokcompose.domain.usecase.GetSimilarMoviesUseCase
import com.app.tiktokcompose.domain.usecase.GetTokenInfoUseCase
import com.app.tiktokcompose.domain.usecase.SearchMoviesUseCase
import com.app.tiktokcompose.feature.daggervisualizer.DaggerGraphViewModel
import com.app.tiktokcompose.feature.daggervisualizer.graph.DaggerGraphTracker
import com.app.tiktokcompose.feature.daggervisualizer.graph.GraphNode
import com.app.tiktokcompose.feature.daggervisualizer.graph.NodeType
import com.app.tiktokcompose.feature.movies.viewmodel.CollectionsViewModel
import com.app.tiktokcompose.feature.movies.viewmodel.MoviesViewModel
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DaggerViewModelFactory @Inject constructor(
    private val getMoviesUseCase: GetMoviesUseCase,
    private val searchMoviesUseCase: SearchMoviesUseCase,
    private val getTokenInfoUseCase: GetTokenInfoUseCase,
    private val getMovieCollectionsUseCase: GetMovieCollectionsUseCase,
    private val getSimilarMoviesUseCase: GetSimilarMoviesUseCase
) : ViewModelProvider.Factory {

    init {
        DaggerGraphTracker.registerNode(
            GraphNode(
                id = "use_case_collections",
                name = "GetMovieCollectionsUseCase",
                type = NodeType.SINGLETON_INSTANCE,
                annotation = "@Binds @Singleton",
                description = "Domain UseCase for fetching curated movie collections.",
                detailedExplanation = "Domain layer UseCase bound in UseCaseModule and injected via DaggerViewModelFactory.",
                generatedCodeSnippet = "fun invoke(category: String?, limit: Int): MovieCollectionPage",
                dependencies = listOf("repository"),
                isCreated = true
            )
        )

        DaggerGraphTracker.registerNode(
            GraphNode(
                id = "use_case_search",
                name = "SearchMoviesUseCase",
                type = NodeType.SINGLETON_INSTANCE,
                annotation = "@Binds @Singleton",
                description = "Domain UseCase for searching movies by user query.",
                detailedExplanation = "Domain layer UseCase injected via DaggerViewModelFactory into MoviesViewModel.",
                generatedCodeSnippet = "fun invoke(query: String, page: Int): List<Movie>",
                dependencies = listOf("repository"),
                isCreated = true
            )
        )

        DaggerGraphTracker.registerNode(
            GraphNode(
                id = "viewmodel_collections",
                name = "CollectionsViewModel",
                type = NodeType.INJECTED_TARGET,
                annotation = "@Inject constructor(GetMovieCollectionsUseCase)",
                description = "UI ViewModel managing movie collections screen state.",
                detailedExplanation = "UI ViewModel initialized dynamically via DaggerViewModelFactory.",
                generatedCodeSnippet = "class CollectionsViewModel @Inject constructor(getMovieCollectionsUseCase)",
                dependencies = listOf("use_case_collections"),
                isCreated = true
            )
        )
    }

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(MoviesViewModel::class.java) -> {
                MoviesViewModel(getMoviesUseCase, searchMoviesUseCase, getTokenInfoUseCase, getSimilarMoviesUseCase) as T
            }
            modelClass.isAssignableFrom(CollectionsViewModel::class.java) -> {
                CollectionsViewModel(getMovieCollectionsUseCase) as T
            }
            modelClass.isAssignableFrom(DaggerGraphViewModel::class.java) -> {
                DaggerGraphViewModel() as T
            }
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
