package com.app.daggervisualizer.data.repository

import com.app.daggervisualizer.data.api.MovieApiService
import com.app.daggervisualizer.data.model.MovieDto
import com.app.daggervisualizer.data.model.TokenInfoResponse
import javax.inject.Inject
import javax.inject.Singleton

interface MovieRepository {
    suspend fun getMovies(page: Int = 1): List<MovieDto>
    suspend fun getTokenInfo(): TokenInfoResponse
}

@Singleton
class MovieRepositoryImpl @Inject constructor(
    private val apiService: MovieApiService
) : MovieRepository {

    override suspend fun getMovies(page: Int): List<MovieDto> {
        val response = apiService.getMovies(limit = 12, page = page)
        return response.docs
    }

    override suspend fun getTokenInfo(): TokenInfoResponse {
        return apiService.getTokenInfo()
    }
}
