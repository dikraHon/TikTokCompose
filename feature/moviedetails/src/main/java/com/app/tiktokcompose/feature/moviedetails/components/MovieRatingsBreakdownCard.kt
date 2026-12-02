package com.app.tiktokcompose.feature.moviedetails.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors
import java.util.Locale

@Composable
fun MovieRatingsBreakdownCard(
    kpRating: Float,
    imdbRating: Float,
    tmdbRating: Float,
    filmCriticsRating: Float,
    russianCriticsRating: Float,
    awaitRating: Float,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "⭐ Все виды оценок и рейтингов",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(16.dp))

            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                RatingRow(label = "КиноПоиск (KP)", value = kpRating)
                RatingRow(label = "IMDb", value = imdbRating)
                RatingRow(label = "TMDB", value = tmdbRating)
                RatingRow(label = "Кинокритики", value = filmCriticsRating)
                RatingRow(label = "Российские кинокритики", value = russianCriticsRating)
                RatingRow(label = "Ожидания (Await)", value = awaitRating)
            }
        }
    }
}

@Composable
private fun RatingRow(
    label: String,
    value: Float
) {
    val progress = (value / 10f).coerceIn(0f, 1f)
    val color = when {
        value >= 8.0f -> DaggerColors.AccentNeon
        value >= 6.0f -> DaggerColors.AccentGold
        value > 0.0f -> DaggerColors.AccentOrange
        else -> Color.DarkGray
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, fontSize = 13.sp, color = Color.LightGray)
            Text(
                text = if (value > 0f) String.format(Locale.US, "%.1f / 10", value) else "N/A",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = color,
            trackColor = DaggerColors.BorderDark
        )
    }
}
