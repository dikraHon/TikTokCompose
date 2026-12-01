package com.app.tiktokcompose.di

import com.app.tiktokcompose.data.api.MovieApiService
import com.app.tiktokcompose.data.repository.MovieRepositoryImpl
import com.app.tiktokcompose.domain.repository.MovieRepository
import com.app.tiktokcompose.feature.daggervisualizer.graph.DaggerGraphTracker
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
