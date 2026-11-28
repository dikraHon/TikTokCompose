package com.app.daggervisualizer.di

import com.app.daggervisualizer.data.api.MovieApiService
import com.app.daggervisualizer.data.repository.MovieRepository
import com.app.daggervisualizer.data.repository.MovieRepositoryImpl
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
