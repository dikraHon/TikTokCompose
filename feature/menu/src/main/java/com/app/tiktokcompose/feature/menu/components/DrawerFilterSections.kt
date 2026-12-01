package com.app.tiktokcompose.feature.menu.components

import androidx.compose.runtime.Composable
import com.app.tiktokcompose.feature.menu.MenuTab

@Composable
fun DrawerFilterSections(
    selectedTab: MenuTab,
    tempSortField: String?,
    onTempSortChange: (String?) -> Unit,
    tempGenres: Set<String>,
    onTempGenresChange: (Set<String>) -> Unit,
    tempYearRanges: Set<String>,
    onTempYearRangesChange: (Set<String>) -> Unit,
    tempCategories: Set<String>,
    onTempCategoriesChange: (Set<String>) -> Unit,
    isSortExpanded: Boolean,
    onToggleSort: () -> Unit,
    isGenreExpanded: Boolean,
    onToggleGenre: () -> Unit,
    isYearExpanded: Boolean,
    onToggleYear: () -> Unit,
    isCategoryExpanded: Boolean,
    onToggleCategory: () -> Unit
) {

    DrawerSortSection(
        tempSortField = tempSortField,
        onTempSortChange = onTempSortChange,
        isSortExpanded = isSortExpanded,
        onToggleSort = onToggleSort
    )

    DrawerGenreSection(
        tempGenres = tempGenres,
        onTempGenresChange = onTempGenresChange,
        isGenreExpanded = isGenreExpanded,
        onToggleGenre = onToggleGenre
    )

    DrawerYearSection(
        tempYearRanges = tempYearRanges,
        onTempYearRangesChange = onTempYearRangesChange,
        isYearExpanded = isYearExpanded,
        onToggleYear = onToggleYear
    )

    DrawerCategorySection(
        selectedTab = selectedTab,
        tempCategories = tempCategories,
        onTempCategoriesChange = onTempCategoriesChange,
        isCategoryExpanded = isCategoryExpanded,
        onToggleCategory = onToggleCategory
    )
}
