package com.app.tiktokcompose.feature.menu.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.domain.model.MovieDto

@Composable
fun DrawerRandomMovieCard(
    randomMovie: MovieDto?,
    isRandomLoading: Boolean,
    onRollRandomMovie: () -> Unit,
    onMovieClick: (MovieDto) -> Unit
) {
    val glassCard = Color(0xFF141A29).copy(alpha = 0.85f)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = glassCard),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp,
            pressedElevation = 10.dp
        ),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            RandomMovieRollerSection(
                isLoading = isRandomLoading,
                onRollClick = onRollRandomMovie
            )

            if (randomMovie != null) {
                Spacer(modifier = Modifier.height(8.dp))
                RandomMoviePreview(
                    movie = randomMovie,
                    onClick = { onMovieClick(randomMovie) }
                )
            }
        }
    }
}