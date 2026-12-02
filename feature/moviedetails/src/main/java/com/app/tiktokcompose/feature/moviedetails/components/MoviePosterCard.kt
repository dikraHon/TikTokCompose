package com.app.tiktokcompose.feature.moviedetails.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.app.tiktokcompose.core.theme.DaggerColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MoviePosterCard(
    name: String,
    alternativeName: String,
    posterUrl: String,
    kpRating: Float,
    imdbRating: Float,
    year: String,
    genres: String,
    countries: String,
    movieLength: Int,
    description: String,
    shortDescription: String,
    movieId: Long,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(320.dp)
                        .background(Color.Black)
                ) {
                    if (posterUrl.isNotEmpty()) {
                        AsyncImage(
                            model = posterUrl,
                            contentDescription = name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        MoviePosterPlaceholder()
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color.Black.copy(alpha = 0.4f),
                                        DaggerColors.DarkContainer
                                    ),
                                    startY = 200f
                                )
                            )
                    )

                    Row(
                        modifier = Modifier
                            .padding(12.dp)
                            .align(Alignment.TopEnd),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (kpRating > 0f) {
                            MovieRatingBadge(rating = kpRating, label = "KP")
                        }
                        if (imdbRating > 0f) {
                            MovieRatingBadge(rating = imdbRating, label = "IMDb")
                        }
                    }
                }

                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = name,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    if (alternativeName.isNotEmpty() && alternativeName != name) {
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = alternativeName,
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (year.toIntOrNull()?.let { it > 0 } == true) {
                            Text(text = "📅 $year", fontSize = 12.sp, color = DaggerColors.AccentCyan)
                        }
                        if (movieLength > 0) {
                            Text(text = "⏳ $movieLength мин", fontSize = 12.sp, color = DaggerColors.AccentCyan)
                        }
                        if (countries.isNotEmpty()) {
                            Text(text = "🌍 $countries", fontSize = 12.sp, color = Color.LightGray)
                        }
                    }

                    val genreList = genres.split(",", "•").map { it.trim() }.filter { it.isNotEmpty() }
                    if (genreList.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(14.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            genreList.forEach { genre ->
                                Box(
                                    modifier = Modifier
                                        .background(Color(0xFF2C3B52), RoundedCornerShape(12.dp))
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = genre.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() },
                                        color = DaggerColors.AccentCyan,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        if (shortDescription.isNotEmpty() || description.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "📖 Описание",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = description.ifEmpty { shortDescription },
                        fontSize = 14.sp,
                        color = Color.LightGray,
                        lineHeight = 20.sp
                    )
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "🆔 Информация из API",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "KinoPoisk ID: $movieId",
                    fontSize = 13.sp,
                    color = DaggerColors.AccentNeon
                )
            }
        }
    }
}
