package com.app.tiktokcompose.feature.components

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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.domain.model.MovieDto
import com.app.tiktokcompose.feature.viewmodel.CollectionsViewModel
import com.app.tiktokcompose.feature.viewmodel.MoviesViewModel

@Composable
fun LiveMoviesTab(
    moviesViewModel: MoviesViewModel,
    collectionsViewModel: CollectionsViewModel,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    isWide: Boolean,
    screenPadding: Dp,
    onMovieClick: (MovieDto) -> Unit
) {
    val accentCyan = DaggerColors.AccentCyan

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(screenPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Tab Selector Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(DaggerColors.DarkContainer, RoundedCornerShape(14.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            val isMovies = selectedTab == "MOVIES"
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (isMovies) accentCyan else Color.Transparent)
                    .clickable { onTabSelected("MOVIES") }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🎬 Фильмы",
                    color = if (isMovies) Color.Black else Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (!isMovies) accentCyan else Color.Transparent)
                    .clickable { onTabSelected("COLLECTIONS") }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "📚 Коллекции",
                    color = if (!isMovies) Color.Black else Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }
        }

        // Random Movie Section (if Movies tab selected)
        if (selectedTab == "MOVIES") {
            RandomMovieCard(
                movie = moviesViewModel.randomMovie,
                isLoading = moviesViewModel.isRandomLoading,
                onRollAgain = { moviesViewModel.fetchRandomMovie() },
                onClickMovie = onMovieClick
            )
        }

        val isLoading = if (selectedTab == "MOVIES") moviesViewModel.isLoading else collectionsViewModel.isLoading
        val errorMessage = if (selectedTab == "MOVIES") moviesViewModel.errorMessage else collectionsViewModel.errorMessage

        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = accentCyan)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = if (selectedTab == "MOVIES") "Загрузка фильмов..." else "Загрузка коллекций...",
                        fontSize = 13.sp,
                        color = Color.LightGray
                    )
                }
            }
        } else if (errorMessage != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "⚠️ $errorMessage",
                        color = DaggerColors.AccentRed,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(onClick = {
                        if (selectedTab == "MOVIES") moviesViewModel.fetchFilteredMovies() else collectionsViewModel.fetchCollections()
                    }) {
                        Text("Повторить запрос")
                    }
                }
            }
        } else if (selectedTab == "MOVIES" && moviesViewModel.movies.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🎬 Фильмы не найдены",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        } else if (selectedTab == "COLLECTIONS" && collectionsViewModel.collections.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "📚 Коллекции не найдены для категории: ${collectionsViewModel.selectedCategory ?: "Все"}",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        } else {
            if (selectedTab == "MOVIES") {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = if (isWide) 190.dp else 160.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(items = moviesViewModel.movies) { movie ->
                        MovieCard(movie = movie, onClick = { onMovieClick(movie) })
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = if (isWide) 220.dp else 170.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(items = collectionsViewModel.collections) { collection ->
                        CollectionCard(
                            collection = collection,
                            onClick = {
                                if (!collection.category.isNullOrBlank()) {
                                    collectionsViewModel.onCategoryChange(collection.category)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
