package com.app.tiktokcompose.data.repository

import com.app.tiktokcompose.data.api.MovieApiService
import com.app.tiktokcompose.domain.model.MovieCollectionResponse
import com.app.tiktokcompose.domain.model.MovieDto
import com.app.tiktokcompose.domain.model.TokenInfoResponse
import com.app.tiktokcompose.domain.repository.MovieRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MovieRepositoryImpl @Inject constructor(
    private val apiService: MovieApiService
) : MovieRepository {

    override suspend fun getMovies(page: Int): List<MovieDto> {
        val response = apiService.getMovies(limit = 12, page = page)
        return response.docs
    }

    override suspend fun getMovieById(id: Long): MovieDto {
        return apiService.getMovieById(id = id)
    }

    override suspend fun searchMovies(query: String, page: Int): List<MovieDto> {
        val response = apiService.searchMovies(query = query, page = page, limit = 12)
        return response.docs
    }

    override suspend fun getRandomMovie(): MovieDto {
        return apiService.getRandomMovie()
    }

    override suspend fun getTokenInfo(): TokenInfoResponse {
        return apiService.getTokenInfo()
    }

    override suspend fun getMovieCollections(
        category: String?,
        nextCursor: String?,
        limit: Int
    ): MovieCollectionResponse {
        return apiService.getMovieCollections(
            category = category?.ifBlank { null },
            next = nextCursor,
            limit = limit
        )
    }
}
