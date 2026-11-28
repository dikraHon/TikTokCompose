package com.app.daggervisualizer.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.app.daggervisualizer.ui.navigation.NavRoute
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun MovieNavDestination(
    route: NavRoute.MovieDetailScreen,
    onClose: () -> Unit
) {
    val darkBg = DaggerColors.DarkBg
    val accentNeon = DaggerColors.AccentNeon
    val accentCyan = DaggerColors.AccentCyan
    val accentGold = DaggerColors.AccentGold
    val cardBg = DaggerColors.DarkContainer

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(darkBg)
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable { onClose() }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Back to Movies (Nav 3)",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                }

                Text(
                    text = "GET_MOVIES_USE_CASE",
                    color = accentNeon,
                    fontSize = 11.sp,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .background(accentNeon.copy(alpha = 0.15f), RoundedCornerShape(6.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = cardBg),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(260.dp)
                                    .background(Color.Black)
                            ) {
                                if (route.posterUrl.isNotEmpty()) {
                                    AsyncImage(
                                        model = route.posterUrl,
                                        contentDescription = route.name,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                } else {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(text = "🎬 No Image Available", color = Color.Gray)
                                    }
                                }

                                if (route.kpRating > 0f) {
                                    Row(
                                        modifier = Modifier
                                            .padding(12.dp)
                                            .align(Alignment.TopEnd)
                                            .background(Color(0xEE000000), RoundedCornerShape(8.dp))
                                            .padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Star,
                                            contentDescription = null,
                                            tint = accentGold,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = String.format("%.1f", route.kpRating),
                                            color = Color.White,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }

                            Column(modifier = Modifier.padding(20.dp)) {
                                Text(
                                    text = route.name,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Year: ${route.year} • Genres: ${route.genres.ifEmpty { "N/A" }}",
                                    fontSize = 13.sp,
                                    color = accentCyan
                                )
                            }
                        }
                    }
                }

                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = cardBg),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text(
                                text = "⚡ Dagger 2 Clean Architecture Pipeline",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = accentNeon
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            val steps = listOf(
                                "1. TikTokApplication (Inits DaggerKinoComponent)",
                                "2. DaggerViewModelFactory (@Inject GetMoviesUseCase)",
                                "3. GetMoviesUseCaseImpl (@Inject MovieRepository)",
                                "4. MovieRepositoryImpl (@Inject MovieApiService)",
                                "5. Retrofit + OkHttpClient (@Provides @Singleton)",
                                "6. DaggerVisualizerViewModel (StateFlow)",
                                "7. Compose Navigation 3 (Type-Safe @Serializable NavRoute)"
                            )
                            steps.forEach { step ->
                                Text(
                                    text = step,
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily.Monospace,
                                    color = Color.LightGray,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 3.dp)
                                        .background(DaggerColors.DarkCardBg, RoundedCornerShape(6.dp))
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onClose,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accentCyan, contentColor = Color.Black),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(text = "Close Screen (Back)", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }
        }
    }
}
