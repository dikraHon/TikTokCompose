package com.app.tiktokcompose.domain.repository

import com.app.tiktokcompose.domain.model.MovieCollectionResponse
import com.app.tiktokcompose.domain.model.MovieDto
import com.app.tiktokcompose.domain.model.TokenInfoResponse

interface MovieRepository {
    suspend fun getMovies(page: Int = 1): List<MovieDto>
    suspend fun getMovieById(id: Long): MovieDto
    suspend fun searchMovies(query: String, page: Int = 1): List<MovieDto>
    suspend fun getRandomMovie(): MovieDto
    suspend fun getTokenInfo(): TokenInfoResponse
    suspend fun getMovieCollections(
        category: String? = null,
        nextCursor: String? = null,
        limit: Int = 10
    ): MovieCollectionResponse
}
