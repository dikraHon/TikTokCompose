package com.app.tiktokcompose.domain.usecase

import com.app.tiktokcompose.domain.model.MovieDto
import com.app.tiktokcompose.domain.repository.MovieRepository
import javax.inject.Inject
import javax.inject.Singleton

interface SearchMoviesUseCase {
    suspend operator fun invoke(query: String, page: Int = 1): List<MovieDto>
}

@Singleton
class SearchMoviesUseCaseImpl @Inject constructor(
    private val movieRepository: MovieRepository
) : SearchMoviesUseCase {
    override suspend operator fun invoke(query: String, page: Int): List<MovieDto> {
        return movieRepository.searchMovies(query = query, page = page)
    }
}
