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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import com.app.tiktokcompose.feature.DaggerVisualizerViewModel

@Composable
fun LiveMoviesTab(
    viewModel: DaggerVisualizerViewModel,
    isWide: Boolean,
    screenPadding: Dp,
    onMovieClick: (MovieDto) -> Unit
) {
    val accentCyan = DaggerColors.AccentCyan
    val accentNeon = DaggerColors.AccentNeon

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(screenPadding),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Segmented Tabs: Movies vs Collections
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(DaggerColors.DarkContainer, RoundedCornerShape(14.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            val isMovies = viewModel.selectedTab == DaggerVisualizerViewModel.MainTab.MOVIES
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(if (isMovies) accentCyan else Color.Transparent)
                    .clickable { viewModel.setTab(DaggerVisualizerViewModel.MainTab.MOVIES) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🎬 Movies",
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
                    .clickable { viewModel.setTab(DaggerVisualizerViewModel.MainTab.COLLECTIONS) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "📚 Collections (/v1.5/list)",
                    color = if (!isMovies) Color.Black else Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                )
            }
        }

        // Category Filter Chips for Collections
        if (viewModel.selectedTab == DaggerVisualizerViewModel.MainTab.COLLECTIONS) {
            Column {
                Text(
                    text = "Filter by Category:",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 2.dp)
                )
                CategoryFilterChips(
                    selectedCategory = viewModel.selectedCategory,
                    onCategorySelected = { viewModel.onCategoryChange(it) }
                )
            }
        }

        // API Stats Header Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (viewModel.selectedTab == DaggerVisualizerViewModel.MainTab.MOVIES)
                            "🌐 API: api.poiskkino.dev/v1.5/movie"
                        else
                            "🌐 API: api.poiskkino.dev/v1.5/list (Collections)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    viewModel.tokenInfo?.let { token ->
                        Text(
                            text = "Remaining Requests: ${token.requestsRemaining ?: "N/A"} / ${token.requestsLimit ?: "N/A"}",
                            fontSize = 12.sp,
                            color = accentNeon
                        )
                    }
                }

                IconButton(
                    onClick = {
                        if (viewModel.selectedTab == DaggerVisualizerViewModel.MainTab.MOVIES) {
                            viewModel.fetchMovies()
                        } else {
                            viewModel.fetchCollections()
                        }
                    },
                    enabled = !viewModel.isLoading
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Refresh",
                        tint = accentCyan
                    )
                }
            }
        }

        if (viewModel.selectedTab == DaggerVisualizerViewModel.MainTab.MOVIES) {
            OutlinedTextField(
                value = viewModel.searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                placeholder = { Text(text = "Search movies by title...", fontSize = 13.sp, color = Color.Gray) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = accentCyan
                    )
                },
                trailingIcon = {
                    if (viewModel.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { viewModel.onSearchQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Clear",
                                tint = Color.Gray
                            )
                        }
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = DaggerColors.DarkContainer,
                    unfocusedContainerColor = DaggerColors.DarkContainer,
                    focusedBorderColor = accentCyan,
                    unfocusedBorderColor = DaggerColors.BorderDark,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )
        }

        if (viewModel.isLoading) {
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
                        text = if (viewModel.selectedTab == DaggerVisualizerViewModel.MainTab.MOVIES) "Loading movies..." else "Loading collections...",
                        fontSize = 13.sp,
                        color = Color.LightGray
                    )
                }
            }
        } else if (viewModel.errorMessage != null) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "⚠️ ${viewModel.errorMessage}",
                        color = DaggerColors.AccentRed,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(onClick = {
                        if (viewModel.selectedTab == DaggerVisualizerViewModel.MainTab.MOVIES) viewModel.fetchMovies() else viewModel.fetchCollections()
                    }) {
                        Text("Retry Request")
                    }
                }
            }
        } else if (viewModel.selectedTab == DaggerVisualizerViewModel.MainTab.MOVIES && viewModel.movies.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🎬 No movies found",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        } else if (viewModel.selectedTab == DaggerVisualizerViewModel.MainTab.COLLECTIONS && viewModel.collections.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "📚 No collections found for category: ${viewModel.selectedCategory ?: "All"}",
                    color = Color.Gray,
                    fontSize = 14.sp
                )
            }
        } else {
            if (viewModel.selectedTab == DaggerVisualizerViewModel.MainTab.MOVIES) {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(minSize = if (isWide) 190.dp else 160.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(items = viewModel.movies) { movie ->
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
                    items(items = viewModel.collections) { collection ->
                        CollectionCard(
                            collection = collection,
                            onClick = {
                                // Filter movies by category or select collection
                                if (!collection.category.isNullOrBlank()) {
                                    viewModel.onCategoryChange(collection.category)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
