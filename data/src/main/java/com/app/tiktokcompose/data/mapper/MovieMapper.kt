package com.app.tiktokcompose.data.mapper

import com.app.tiktokcompose.data.model.CountryDto
import com.app.tiktokcompose.data.model.GenreDto
import com.app.tiktokcompose.data.model.MovieCollectionDto
import com.app.tiktokcompose.data.model.MovieCollectionResponse
import com.app.tiktokcompose.data.model.MovieDto
import com.app.tiktokcompose.data.model.RatingDto
import com.app.tiktokcompose.data.model.TokenInfoResponse
import com.app.tiktokcompose.domain.model.Country
import com.app.tiktokcompose.domain.model.Genre
import com.app.tiktokcompose.domain.model.Movie
import com.app.tiktokcompose.domain.model.MovieCollection
import com.app.tiktokcompose.domain.model.MovieCollectionPage
import com.app.tiktokcompose.domain.model.Rating
import com.app.tiktokcompose.domain.model.TokenInfo

fun MovieDto.toDomain(): Movie = Movie(
    id = id,
    name = name.orEmpty(),
    alternativeName = alternativeName.orEmpty(),
    enName = enName.orEmpty(),
    year = year ?: 0,
    description = description.orEmpty(),
    shortDescription = shortDescription.orEmpty(),
    movieLength = movieLength ?: 0,
    rating = rating?.toDomain() ?: Rating(),
    posterUrl = poster?.url ?: poster?.previewUrl.orEmpty(),
    posterPreviewUrl = poster?.previewUrl ?: poster?.url.orEmpty(),
    backdropUrl = backdrop?.url ?: backdrop?.previewUrl.orEmpty(),
    genres = genres?.map { it.toDomain() }.orEmpty(),
    countries = countries?.map { it.toDomain() }.orEmpty(),
    type = type.orEmpty()
)

fun RatingDto.toDomain(): Rating = Rating(
    kp = kp ?: 0.0,
    imdb = imdb ?: 0.0,
    tmdb = tmdb ?: 0.0,
    filmCritics = filmCritics ?: 0.0,
    russianFilmCritics = russianFilmCritics ?: 0.0,
    await = await ?: 0.0
)

fun GenreDto.toDomain(): Genre = Genre(
    name = name.orEmpty()
)

fun CountryDto.toDomain(): Country = Country(
    name = name.orEmpty()
)

fun TokenInfoResponse.toDomain(): TokenInfo = TokenInfo(
    requestsLimit = requestsLimit ?: 0,
    requestsUsed = requestsUsed ?: 0,
    requestsRemaining = requestsRemaining ?: 0,
    ttl = ttl ?: 0,
    resetAt = resetAt.orEmpty()
)

fun MovieCollectionDto.toDomain(): MovieCollection = MovieCollection(
    category = category.orEmpty(),
    slug = slug.orEmpty(),
    moviesCount = moviesCount ?: 0,
    coverUrl = cover?.url ?: cover?.previewUrl.orEmpty(),
    coverPreviewUrl = cover?.previewUrl ?: cover?.url.orEmpty(),
    name = name.orEmpty(),
    updatedAt = updatedAt.orEmpty(),
    createdAt = createdAt.orEmpty()
)

fun MovieCollectionResponse.toDomain(): MovieCollectionPage = MovieCollectionPage(
    collections = docs.map { it.toDomain() },
    limit = limit ?: 0,
    next = next,
    prev = prev,
    hasNext = hasNext ?: false,
    hasPrev = hasPrev ?: false,
    total = total ?: 0
)
