package com.app.tiktokcompose.data.api

import com.app.tiktokcompose.domain.model.MovieCollectionResponse
import com.app.tiktokcompose.domain.model.MovieDto
import com.app.tiktokcompose.domain.model.MovieResponse
import com.app.tiktokcompose.domain.model.TokenInfoResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface MovieApiService {

    @GET("v1.5/movie")
    suspend fun getMovies(
        @Query("limit") limit: Int = 10,
        @Query("page") page: Int = 1,
        @Query("notNullFields") notNullFields: List<String> = listOf("name", "poster.url")
    ): MovieResponse

    @GET("v1.5/movie/{id}")
    suspend fun getMovieById(
        @Path("id") id: Long
    ): MovieDto

    @GET("v1.5/movie/search")
    suspend fun searchMovies(
        @Query("query") query: String,
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 10
    ): MovieResponse

    @GET("v1.5/movie/random")
    suspend fun getRandomMovie(): MovieDto

    @GET("v1.5/token")
    suspend fun getTokenInfo(): TokenInfoResponse

    @GET("v1.5/list")
    suspend fun getMovieCollections(
        @Query("category") category: String? = null,
        @Query("next") next: String? = null,
        @Query("limit") limit: Int = 10,
        @Query("notNullFields") notNullFields: List<String> = listOf("name", "cover.url")
    ): MovieCollectionResponse
}
