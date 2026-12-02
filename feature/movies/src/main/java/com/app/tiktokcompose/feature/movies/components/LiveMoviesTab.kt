package com.app.tiktokcompose.feature.movies.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.domain.model.Movie
import com.app.tiktokcompose.feature.movies.viewmodel.CollectionsViewModel
import com.app.tiktokcompose.feature.movies.viewmodel.MoviesViewModel

@Composable
fun LiveMoviesTab(
    moviesViewModel: MoviesViewModel,
    collectionsViewModel: CollectionsViewModel,
    selectedTab: String,
    isWide: Boolean,
    screenPadding: Dp,
    onMovieClick: (Movie) -> Unit
) {
    val accentCyan = DaggerColors.AccentCyan
    val moviesUiState by moviesViewModel.uiState.collectAsState()
    val collectionsUiState by collectionsViewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(screenPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        val isLoading = if (selectedTab == "MOVIES") moviesUiState.isLoading else collectionsUiState.isLoading
        val errorMessage = if (selectedTab == "MOVIES") moviesUiState.errorMessage else collectionsUiState.errorMessage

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
        } else if (selectedTab == "MOVIES" && moviesUiState.movies.isEmpty()) {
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
        } else if (selectedTab == "COLLECTIONS" && collectionsUiState.collections.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "📚 Коллекции не найдены",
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
                    items(items = moviesUiState.movies) { movie ->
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
                    items(items = collectionsUiState.collections) { collection ->
                        CollectionCard(
                            collection = collection,
                            onClick = {
                                if (collection.category.isNotEmpty()) {
                                    collectionsViewModel.onCategoriesChange(setOf(collection.category))
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
