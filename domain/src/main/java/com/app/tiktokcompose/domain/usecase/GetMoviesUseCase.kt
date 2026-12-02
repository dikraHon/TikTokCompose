package com.app.tiktokcompose.domain.usecase

import com.app.tiktokcompose.domain.model.Movie
import com.app.tiktokcompose.domain.repository.MovieRepository
import javax.inject.Inject
import javax.inject.Singleton

interface GetMoviesUseCase {
    suspend operator fun invoke(page: Int = 1): List<Movie>
}

@Singleton
class GetMoviesUseCaseImpl @Inject constructor(
    private val movieRepository: MovieRepository
) : GetMoviesUseCase {
    override suspend operator fun invoke(page: Int): List<Movie> {
        return movieRepository.getMovies(page = page)
    }
}
