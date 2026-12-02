package com.app.tiktokcompose.feature.movies

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.domain.model.Movie
import com.app.tiktokcompose.feature.menu.AppNavigationDrawer
import com.app.tiktokcompose.feature.menu.MenuTab
import com.app.tiktokcompose.feature.movies.components.LiveMoviesTab
import com.app.tiktokcompose.feature.movies.viewmodel.CollectionsViewModel
import com.app.tiktokcompose.feature.movies.viewmodel.MoviesViewModel
import kotlinx.coroutines.launch

@Composable
fun MoviesListPrimaryScreen(
    moviesViewModel: MoviesViewModel,
    collectionsViewModel: CollectionsViewModel,
    onOpenDaggerTree: () -> Unit,
    onMovieClick: (Movie) -> Unit
) {
    val darkBg = DaggerColors.DarkBg
    val accentCyan = DaggerColors.AccentCyan
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var currentTab by remember { mutableStateOf("MOVIES") }

    val moviesUiState by moviesViewModel.uiState.collectAsState()
    val collectionsUiState by collectionsViewModel.uiState.collectAsState()

    AppNavigationDrawer(
        drawerState = drawerState,
        selectedTab = if (currentTab == "MOVIES") MenuTab.MOVIES else MenuTab.COLLECTIONS,
        selectedCategories = collectionsUiState.selectedCategories,
        selectedGenres = moviesUiState.selectedGenres,
        selectedYearRanges = moviesUiState.selectedYearRanges,
        selectedSortField = moviesUiState.selectedSortField,
        searchQuery = moviesUiState.searchQuery,
        tokenInfo = moviesUiState.tokenInfo,
        randomMovie = moviesUiState.randomMovie,
        isRandomLoading = moviesUiState.isRandomLoading,
        onRollRandomMovie = { moviesViewModel.fetchRandomMovie() },
        onSelectTab = { tab ->
            currentTab = if (tab == MenuTab.MOVIES) "MOVIES" else "COLLECTIONS"
            scope.launch { drawerState.close() }
        },
        onCategoriesSelected = { categories ->
            collectionsViewModel.onCategoriesChange(categories)
        },
        onSearchQueryChange = { query ->
            moviesViewModel.onSearchQueryChange(query)
        },
        onApplyFilters = { genres, yearRanges, sortField ->
            moviesViewModel.applyFilters(genres, yearRanges, sortField)
            scope.launch { drawerState.close() }
        },
        onResetFilters = {
            moviesViewModel.resetFilters()
            scope.launch { drawerState.close() }
        },
        onOpenDaggerTree = {
            scope.launch { drawerState.close() }
            onOpenDaggerTree()
        },
        onRefreshData = {
            if (currentTab == "MOVIES") {
                moviesViewModel.fetchFilteredMovies()
            } else {
                collectionsViewModel.fetchCollections()
            }
        },
        onMovieClick = onMovieClick
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(darkBg)
                .padding(top = 50.dp, bottom = 50.dp)
        ) {
            val isWide = maxWidth >= 600.dp
            val screenPadding = if (isWide) 24.dp else 16.dp

            Box(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = screenPadding, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box {
                            IconButton(
                                onClick = { scope.launch { drawerState.open() } }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Menu,
                                    contentDescription = "Open Navigation Menu",
                                    tint = accentCyan,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            if (moviesUiState.activeFilterCount > 0) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .size(16.dp)
                                        .clip(CircleShape)
                                        .background(DaggerColors.AccentOrange),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${moviesUiState.activeFilterCount}",
                                        color = Color.Black,
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { scope.launch { drawerState.open() } }
                        ) {
                            Text(
                                text = if (currentTab == "MOVIES") "🎬 Фильмы и Сериалы" else "📚 Коллекции Кино",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Нажмите ☰ для меню и фильтров",
                                style = MaterialTheme.typography.bodySmall,
                                color = accentCyan
                            )
                        }
                    }

                    LiveMoviesTab(
                        moviesViewModel = moviesViewModel,
                        collectionsViewModel = collectionsViewModel,
                        selectedTab = currentTab,
                        isWide = isWide,
                        screenPadding = screenPadding,
                        onMovieClick = onMovieClick
                    )
                }

                ExtendedFloatingActionButton(
                    onClick = onOpenDaggerTree,
                    containerColor = accentCyan,
                    contentColor = Color.Black,
                    elevation = FloatingActionButtonDefaults.elevation(8.dp),
                    shape = RoundedCornerShape(28.dp),
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(20.dp),
                    icon = {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Dagger 2 Scheme",
                            tint = Color.Black
                        )
                    },
                    text = {
                        Text(
                            text = "Dagger 2 Scheme",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 13.sp
                        )
                    }
                )
            }
        }
    }
}
