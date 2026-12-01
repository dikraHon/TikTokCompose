package com.app.tiktokcompose.feature.menu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DrawerState
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.app.tiktokcompose.domain.model.MovieDto
import com.app.tiktokcompose.domain.model.TokenInfoResponse
import com.app.tiktokcompose.feature.menu.components.DrawerActionButtons
import com.app.tiktokcompose.feature.menu.components.DrawerFilterSections
import com.app.tiktokcompose.feature.menu.components.DrawerHeader
import com.app.tiktokcompose.feature.menu.components.DrawerMenuTabs
import com.app.tiktokcompose.feature.menu.components.DrawerRandomMovieCard
import com.app.tiktokcompose.feature.menu.components.DrawerSearchSection

@Composable
fun AppNavigationDrawer(
    drawerState: DrawerState,
    selectedTab: MenuTab,
    selectedCategories: Set<String>,
    selectedGenres: Set<String>,
    selectedYearRanges: Set<String>,
    selectedSortField: String?,
    searchQuery: String,
    tokenInfo: TokenInfoResponse?,
    randomMovie: MovieDto?,
    isRandomLoading: Boolean,
    onRollRandomMovie: () -> Unit,
    onSelectTab: (MenuTab) -> Unit,
    onCategoriesSelected: (Set<String>) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onApplyFilters: (genres: Set<String>, yearRanges: Set<String>, sortField: String?) -> Unit,
    onResetFilters: () -> Unit,
    onOpenDaggerTree: () -> Unit,
    onRefreshData: () -> Unit,
    onMovieClick: (MovieDto) -> Unit,
    content: @Composable () -> Unit
) {
    val glassBg = Color(0xFF0C101B).copy(alpha = 0.85f)

    var tempGenres by remember(selectedGenres) { mutableStateOf(selectedGenres) }
    var tempYearRanges by remember(selectedYearRanges) { mutableStateOf(selectedYearRanges) }
    var tempSortField by remember(selectedSortField) { mutableStateOf(selectedSortField) }
    var tempCategories by remember(selectedCategories) { mutableStateOf(selectedCategories) }

    // Expandable columns states
    var isSortExpanded by remember { mutableStateOf(false) }
    var isGenreExpanded by remember { mutableStateOf(false) }
    var isYearExpanded by remember { mutableStateOf(false) }
    var isCategoryExpanded by remember { mutableStateOf(false) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = true,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = glassBg,
                modifier = Modifier
                    .width(320.dp)
                    .fillMaxHeight()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    // Header & API Status
                    DrawerHeader(
                        tokenInfo = tokenInfo,
                        onRefreshData = onRefreshData
                    )

                    // Navigation Tabs
                    DrawerMenuTabs(
                        selectedTab = selectedTab,
                        onSelectTab = onSelectTab
                    )

                    // Random Movie Roulette
                    DrawerRandomMovieCard(
                        randomMovie = randomMovie,
                        isRandomLoading = isRandomLoading,
                        onRollRandomMovie = onRollRandomMovie,
                        onMovieClick = onMovieClick
                    )

                    // Search
                    DrawerSearchSection(
                        searchQuery = searchQuery,
                        onSearchQueryChange = onSearchQueryChange
                    )

                    // Filter & Sort Sections
                    DrawerFilterSections(
                        selectedTab = selectedTab,
                        tempSortField = tempSortField,
                        onTempSortChange = { tempSortField = it },
                        tempGenres = tempGenres,
                        onTempGenresChange = { tempGenres = it },
                        tempYearRanges = tempYearRanges,
                        onTempYearRangesChange = { tempYearRanges = it },
                        tempCategories = tempCategories,
                        onTempCategoriesChange = {
                            tempCategories = it
                            onCategoriesSelected(it)
                        },
                        isSortExpanded = isSortExpanded,
                        onToggleSort = { isSortExpanded = !isSortExpanded },
                        isGenreExpanded = isGenreExpanded,
                        onToggleGenre = { isGenreExpanded = !isGenreExpanded },
                        isYearExpanded = isYearExpanded,
                        onToggleYear = { isYearExpanded = !isYearExpanded },
                        isCategoryExpanded = isCategoryExpanded,
                        onToggleCategory = { isCategoryExpanded = !isCategoryExpanded }
                    )

                    // Action Buttons (Reset, Apply, Dagger Graph)
                    DrawerActionButtons(
                        onReset = {
                            tempGenres = emptySet()
                            tempYearRanges = emptySet()
                            tempSortField = null
                            tempCategories = emptySet()
                            onResetFilters()
                        },
                        onApply = {
                            onApplyFilters(tempGenres, tempYearRanges, tempSortField)
                            onCategoriesSelected(tempCategories)
                        },
                        onOpenDaggerTree = onOpenDaggerTree
                    )

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    ) {
        content()
    }
}
