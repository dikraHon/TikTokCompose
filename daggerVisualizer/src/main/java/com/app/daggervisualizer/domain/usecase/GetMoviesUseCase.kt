package com.app.daggervisualizer.domain.usecase

import com.app.daggervisualizer.data.model.MovieDto
import com.app.daggervisualizer.data.repository.MovieRepository
import javax.inject.Inject
import javax.inject.Singleton

interface GetMoviesUseCase {
    suspend operator fun invoke(page: Int = 1): List<MovieDto>
}

@Singleton
class GetMoviesUseCaseImpl @Inject constructor(
    private val movieRepository: MovieRepository
) : GetMoviesUseCase {
    override suspend operator fun invoke(page: Int): List<MovieDto> {
        return movieRepository.getMovies(page = page)
    }
}
