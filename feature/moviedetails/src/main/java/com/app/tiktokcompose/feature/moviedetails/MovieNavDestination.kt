package com.app.tiktokcompose.feature.moviedetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.feature.moviedetails.components.MovieBackButton
import com.app.tiktokcompose.feature.moviedetails.components.MovieCloseButton
import com.app.tiktokcompose.feature.moviedetails.components.MoviePosterCard
import com.app.tiktokcompose.feature.moviedetails.components.MovieRatingsBreakdownCard
import com.app.tiktokcompose.feature.moviedetails.components.MovieVideoPlayerCard
import com.app.tiktokcompose.navigation.NavRoute

@Composable
fun MovieNavDestination(
    route: NavRoute.MovieDetailScreen,
    onClose: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DaggerColors.DarkBg)
            .padding(top = 50.dp, bottom = 50.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                MovieBackButton(onClick = onClose)
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    MoviePosterCard(
                        name = route.name,
                        alternativeName = route.alternativeName,
                        posterUrl = route.posterUrl,
                        kpRating = route.kpRating,
                        imdbRating = route.imdbRating,
                        year = route.year.toString(),
                        genres = route.genres,
                        countries = route.countries,
                        movieLength = route.movieLength,
                        description = route.description,
                        shortDescription = route.shortDescription,
                        movieId = route.movieId
                    )
                }

                item {
                    MovieVideoPlayerCard(posterUrl = route.posterUrl)
                }

                item {
                    MovieRatingsBreakdownCard(
                        kpRating = route.kpRating,
                        imdbRating = route.imdbRating,
                        tmdbRating = route.tmdbRating,
                        filmCriticsRating = route.filmCriticsRating,
                        russianCriticsRating = route.russianCriticsRating,
                        awaitRating = route.awaitRating
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            MovieCloseButton(onClick = onClose)
        }
    }
}
