package com.app.tiktokcompose.domain.repository

import com.app.tiktokcompose.domain.model.Movie
import com.app.tiktokcompose.domain.model.MovieCollectionPage
import com.app.tiktokcompose.domain.model.TokenInfo

interface MovieRepository {
    suspend fun getMovies(page: Int = 1): List<Movie>
    suspend fun getMovieById(id: Long): Movie
    suspend fun searchMovies(query: String, page: Int = 1): List<Movie>
    suspend fun getRandomMovie(): Movie
    suspend fun getTokenInfo(): TokenInfo
    suspend fun getMovieCollections(
        category: String? = null,
        nextCursor: String? = null,
        limit: Int = 10
    ): MovieCollectionPage

    suspend fun getSimilarMovies(movieId: Long): List<Movie>
}
