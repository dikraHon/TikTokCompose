package com.app.tiktokcompose.data.model

import com.google.gson.annotations.SerializedName

data class MovieResponse(
    @SerializedName("docs") val docs: List<MovieDto> = emptyList(),
    @SerializedName("total") val total: Int? = null,
    @SerializedName("limit") val limit: Int? = null,
    @SerializedName("page") val page: Int? = null,
    @SerializedName("pages") val pages: Int? = null,
    @SerializedName("next") val next: String? = null,
    @SerializedName("hasNext") val hasNext: Boolean? = null
)

data class MovieDto(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String? = null,
    @SerializedName("alternativeName") val alternativeName: String? = null,
    @SerializedName("enName") val enName: String? = null,
    @SerializedName("year") val year: Int? = null,
    @SerializedName("description") val description: String? = null,
    @SerializedName("shortDescription") val shortDescription: String? = null,
    @SerializedName("movieLength") val movieLength: Int? = null,
    @SerializedName("rating") val rating: RatingDto? = null,
    @SerializedName("poster") val poster: ImageUrlDto? = null,
    @SerializedName("backdrop") val backdrop: ImageUrlDto? = null,
    @SerializedName("genres") val genres: List<GenreDto>? = emptyList(),
    @SerializedName("countries") val countries: List<CountryDto>? = emptyList(),
    @SerializedName("type") val type: String? = null
)

data class RatingDto(
    @SerializedName("kp") val kp: Double? = null,
    @SerializedName("imdb") val imdb: Double? = null,
    @SerializedName("tmdb") val tmdb: Double? = null,
    @SerializedName("filmCritics") val filmCritics: Double? = null,
    @SerializedName("russianFilmCritics") val russianFilmCritics: Double? = null,
    @SerializedName("await") val await: Double? = null
)

data class ImageUrlDto(
    @SerializedName("url") val url: String? = null,
    @SerializedName("previewUrl") val previewUrl: String? = null
)

data class GenreDto(
    @SerializedName("name") val name: String? = null
)

data class CountryDto(
    @SerializedName("name") val name: String? = null
)

data class TokenInfoResponse(
    @SerializedName("requestsLimit") val requestsLimit: Int? = null,
    @SerializedName("requestsUsed") val requestsUsed: Int? = null,
    @SerializedName("requestsRemaining") val requestsRemaining: Int? = null,
    @SerializedName("ttl") val ttl: Int? = null,
    @SerializedName("resetAt") val resetAt: String? = null
)

data class MovieCollectionResponse(
    @SerializedName("docs") val docs: List<MovieCollectionDto> = emptyList(),
    @SerializedName("limit") val limit: Int? = null,
    @SerializedName("next") val next: String? = null,
    @SerializedName("prev") val prev: String? = null,
    @SerializedName("hasNext") val hasNext: Boolean? = null,
    @SerializedName("hasPrev") val hasPrev: Boolean? = null,
    @SerializedName("total") val total: Int? = null
)

data class MovieCollectionDto(
    @SerializedName("category") val category: String? = null,
    @SerializedName("slug") val slug: String? = null,
    @SerializedName("moviesCount") val moviesCount: Int? = null,
    @SerializedName("cover") val cover: CollectionCoverDto? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("updatedAt") val updatedAt: String? = null,
    @SerializedName("createdAt") val createdAt: String? = null
)

data class CollectionCoverDto(
    @SerializedName("url") val url: String? = null,
    @SerializedName("previewUrl") val previewUrl: String? = null
)
