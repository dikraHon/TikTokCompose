package com.app.tiktokcompose.data.repository

import com.app.tiktokcompose.data.api.MovieApiService
import com.app.tiktokcompose.data.mapper.toDomain
import com.app.tiktokcompose.domain.model.Movie
import com.app.tiktokcompose.domain.model.MovieCollectionPage
import com.app.tiktokcompose.domain.model.TokenInfo
import com.app.tiktokcompose.domain.repository.MovieRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MovieRepositoryImpl @Inject constructor(
    private val apiService: MovieApiService
) : MovieRepository {

    override suspend fun getMovies(page: Int): List<Movie> {
        val response = apiService.getMovies(limit = 12, page = page)
        return response.docs.map { it.toDomain() }
    }

    override suspend fun getMovieById(id: Long): Movie {
        return apiService.getMovieById(id = id).toDomain()
    }

    override suspend fun searchMovies(query: String, page: Int): List<Movie> {
        val response = apiService.searchMovies(query = query, page = page, limit = 12)
        return response.docs.map { it.toDomain() }
    }

    override suspend fun getRandomMovie(): Movie {
        return apiService.getRandomMovie().toDomain()
    }

    override suspend fun getTokenInfo(): TokenInfo {
        return apiService.getTokenInfo().toDomain()
    }

    override suspend fun getMovieCollections(
        category: String?,
        nextCursor: String?,
        limit: Int
    ): MovieCollectionPage {
        val response = apiService.getMovieCollections(
            category = category?.ifBlank { null },
            next = nextCursor,
            limit = limit
        )
        return response.toDomain()
    }

    override suspend fun getSimilarMovies(movieId: Long): List<Movie> {
        val all = getMovies(page = 1)
        val target = all.firstOrNull { it.id == movieId }
        val genre = target?.genres?.firstOrNull()?.name

        return runCatching {
            if (genre != null) {
                all.filter {
                    it.id != movieId && it.genres.any { q ->
                        q.name.equals(other = genre, ignoreCase = true)
                    }
                }
            } else {
                all.filter { it.id != movieId }.take(n = 5)
            }
        }.getOrDefault(emptyList())
    }
}