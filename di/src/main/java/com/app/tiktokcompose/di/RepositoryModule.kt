package com.app.tiktokcompose.di

import com.app.tiktokcompose.data.api.MovieApiService
import com.app.tiktokcompose.data.repository.MovieRepositoryImpl
import com.app.tiktokcompose.domain.repository.MovieRepository
import com.app.tiktokcompose.feature.daggervisualizer.graph.DaggerGraphTracker
import com.app.tiktokcompose.feature.daggervisualizer.graph.GraphNode
import com.app.tiktokcompose.feature.daggervisualizer.graph.NodeType
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class RepositoryModule {

    @Provides
    @Singleton
    fun provideMovieRepository(
        apiService: MovieApiService
    ): MovieRepository {
        val repository = MovieRepositoryImpl(apiService)

        DaggerGraphTracker.registerNode(
            GraphNode(
                id = "filter_repository",
                name = "MovieFilterRepository",
                type = NodeType.SINGLETON_INSTANCE,
                annotation = "@Provides @Singleton",
                description = "Filter & Search repository for movies by genre, year, and rating.",
                detailedExplanation = "Dynamically registered Dagger dependency node created when MovieRepositoryImpl is initialized.",
                generatedCodeSnippet = """
                    fun fetchFilteredMovies(genres: Set<String>, yearRanges: Set<String>): List<Movie>
                """.trimIndent(),
                dependencies = listOf("repository"),
                isCreated = true
            )
        )

        DaggerGraphTracker.log(
            title = "@Provides MovieRepository",
            detail = "Instantiated MovieRepositoryImpl @0x${Integer.toHexString(repository.hashCode())} with injected MovieApiService.",
            codeSnippet = """
                @Provides
                @Singleton
                fun provideMovieRepository(apiService: MovieApiService): MovieRepository {
                    return MovieRepositoryImpl(apiService)
                }
            """.trimIndent()
        )

        return repository
    }
}
