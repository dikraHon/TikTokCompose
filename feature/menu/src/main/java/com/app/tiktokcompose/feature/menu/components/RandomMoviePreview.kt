package com.app.tiktokcompose.feature.menu.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLocale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.domain.model.Movie

@Composable
fun RandomMoviePreview(
    movie: Movie,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        MoviePosterThumbnail(movie = movie)
        Spacer(modifier = Modifier.width(10.dp))
        MovieInfoColumn(
            movie = movie,
            modifier = Modifier.weight(weight = 1f)
        )
    }
}

@Composable
private fun MoviePosterThumbnail(
    movie: Movie,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .width(50.dp)
            .height(70.dp)
            .background(
                color = Color.Black,
                shape = RoundedCornerShape(6.dp)
            )
    ) {
        val posterUrl = movie.posterPreviewUrl.ifEmpty { movie.posterUrl }
        if (posterUrl.isNotEmpty()) {
            AsyncImage(
                model = posterUrl,
                contentDescription = movie.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("🎬", fontSize = 16.sp)
            }
        }
    }
}

@Composable
private fun MovieInfoColumn(
    movie: Movie,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = movie.name.ifEmpty { movie.alternativeName.ifEmpty { "Фильм" } },
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(2.dp))
        MovieMetaRow(movie = movie)
    }
}

@Composable
private fun MovieMetaRow(
    movie: Movie,
    modifier: Modifier = Modifier
) {
    val locale = LocalLocale.current.platformLocale

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (movie.rating.kp > 0.0) {
            RatingBadge(rating = movie.rating.kp.toFloat(), locale = locale)
            Spacer(modifier = Modifier.width(6.dp))
        }
        Text(
            text = if (movie.year > 0) "${movie.year}" else "",
            fontSize = 11.sp,
            color = Color.Gray
        )
    }
}

@Composable
private fun RatingBadge(
    rating: Float,
    locale: java.util.Locale,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = null,
            tint = DaggerColors.AccentGold,
            modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(2.dp))
        Text(
            text = String.format(locale, "%.1f", rating),
            fontSize = 11.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}
