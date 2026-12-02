package com.app.tiktokcompose.domain.usecase

import com.app.tiktokcompose.domain.model.Movie
import com.app.tiktokcompose.domain.repository.MovieRepository
import javax.inject.Inject
import javax.inject.Singleton

interface GetSimilarMoviesUseCase {
    suspend operator fun invoke(movieId: Long): List<Movie>
}

@Singleton
class GetSimilarMoviesUseCaseImpl @Inject constructor(
    private val movieRepository: MovieRepository
) : GetSimilarMoviesUseCase {
    override suspend operator fun invoke(movieId: Long): List<Movie> {
        return movieRepository.getSimilarMovies(movieId)
    }
}
