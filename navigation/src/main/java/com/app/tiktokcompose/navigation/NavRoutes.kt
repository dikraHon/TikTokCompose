package com.app.tiktokcompose.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface NavRoute {
    @Serializable
    data object MoviesList : NavRoute

    @Serializable
    data object DaggerTreeGraph : NavRoute

    @Serializable
    data class NodeDetailScreen(
        val nodeId: String,
        val nodeName: String,
        val annotation: String,
        val description: String,
        val detailedExplanation: String,
        val generatedCodeSnippet: String,
        val createdAddress: String,
        val isCreated: Boolean
    ) : NavRoute

    @Serializable
    data class MovieDetailScreen(
        val movieId: Long,
        val name: String,
        val year: Int,
        val kpRating: Float,
        val imdbRating: Float = 0f,
        val tmdbRating: Float = 0f,
        val filmCriticsRating: Float = 0f,
        val russianCriticsRating: Float = 0f,
        val awaitRating: Float = 0f,
        val posterUrl: String,
        val genres: String,
        val description: String = "",
        val shortDescription: String = "",
        val movieLength: Int = 0,
        val alternativeName: String = "",
        val countries: String = ""
    ) : NavRoute
}
