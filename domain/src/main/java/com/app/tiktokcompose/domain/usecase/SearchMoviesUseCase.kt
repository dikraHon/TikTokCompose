package com.app.tiktokcompose.domain.usecase

import com.app.tiktokcompose.domain.model.Movie
import com.app.tiktokcompose.domain.repository.MovieRepository
import javax.inject.Inject
import javax.inject.Singleton

interface SearchMoviesUseCase {
    suspend operator fun invoke(query: String, page: Int = 1): List<Movie>
}

@Singleton
class SearchMoviesUseCaseImpl @Inject constructor(
    private val movieRepository: MovieRepository
) : SearchMoviesUseCase {
    override suspend operator fun invoke(query: String, page: Int): List<Movie> {
        return movieRepository.searchMovies(query = query, page = page)
    }
}
