package com.app.tiktokcompose.feature.components

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DrawerState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.domain.model.TokenInfoResponse
import com.app.tiktokcompose.feature.DaggerVisualizerViewModel

@Composable
fun AppNavigationDrawer(
    drawerState: DrawerState,
    selectedTab: DaggerVisualizerViewModel.MainTab,
    selectedCategory: String?,
    selectedGenre: String?,
    selectedYearRange: String?,
    selectedSortField: String?,
    searchQuery: String,
    tokenInfo: TokenInfoResponse?,
    onSelectTab: (DaggerVisualizerViewModel.MainTab) -> Unit,
    onCategorySelected: (String?) -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onApplyFilters: (genre: String?, yearRange: String?, sortField: String?) -> Unit,
    onResetFilters: () -> Unit,
    onOpenDaggerTree: () -> Unit,
    onRefreshData: () -> Unit,
    content: @Composable () -> Unit
) {
    val accentCyan = DaggerColors.AccentCyan
    val accentNeon = DaggerColors.AccentNeon

    var tempGenre by remember(selectedGenre) { mutableStateOf(selectedGenre) }
    var tempYearRange by remember(selectedYearRange) { mutableStateOf(selectedYearRange) }
    var tempSortField by remember(selectedSortField) { mutableStateOf(selectedSortField) }

    val genres = listOf(
        null to "Все жанры",
        "комедия" to "Комедия",
        "драма" to "Драма",
        "боевик" to "Боевик",
        "триллер" to "Триллер",
        "фантастика" to "Фантастика",
        "ужасы" to "Ужасы",
        "мультфильм" to "Мультфильм"
    )

    val yearRanges = listOf(
        null to "Все годы",
        "2024-2026" to "2024–2026",
        "2020-2023" to "2020–2023",
        "2010-2019" to "2010–2019",
        "2000-2009" to "2000–2009",
        "1890-1999" to "до 2000"
    )

    val sortFields = listOf(
        null to "По умолчанию",
        "rating.kp" to "По рейтингу",
        "year" to "По году",
        "name" to "По названию"
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = true,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = DaggerColors.DarkBg,
                modifier = Modifier
                    .width(310.dp)
                    .fillMaxHeight()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Header Section
                    Column {
                        Text(
                            text = "🎬 КиноПоиск Live",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "api.poiskkino.dev",
                            fontSize = 11.sp,
                            color = accentCyan,
                            fontFamily = FontFamily.Monospace
                        )
                    }

                    // API Limit Status Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "⚡ API Лимит Запросов",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Gray
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Осталось: ${tokenInfo?.requestsRemaining ?: "N/A"} / ${tokenInfo?.requestsLimit ?: "N/A"}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = accentNeon,
                                    fontFamily = FontFamily.Monospace
                                )
                            }

                            IconButton(onClick = onRefreshData) {
                                Icon(
                                    imageVector = Icons.Default.Refresh,
                                    contentDescription = "Refresh",
                                    tint = accentCyan
                                )
                            }
                        }
                    }

                    // Navigation Section Items
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Разделы:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )

                        NavigationDrawerItem(
                            label = { Text("🎬 Фильмы", fontWeight = FontWeight.Bold) },
                            selected = selectedTab == DaggerVisualizerViewModel.MainTab.MOVIES,
                            onClick = { onSelectTab(DaggerVisualizerViewModel.MainTab.MOVIES) },
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = accentCyan,
                                selectedTextColor = Color.Black,
                                unselectedContainerColor = DaggerColors.DarkContainer,
                                unselectedTextColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )

                        NavigationDrawerItem(
                            label = { Text("📚 Коллекции", fontWeight = FontWeight.Bold) },
                            selected = selectedTab == DaggerVisualizerViewModel.MainTab.COLLECTIONS,
                            onClick = { onSelectTab(DaggerVisualizerViewModel.MainTab.COLLECTIONS) },
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = accentCyan,
                                selectedTextColor = Color.Black,
                                unselectedContainerColor = DaggerColors.DarkContainer,
                                unselectedTextColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }

                    // Embedded Search Field
                    Column {
                        Text(
                            text = "Поиск:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = onSearchQueryChange,
                            placeholder = { Text("Название фильма...", fontSize = 12.sp, color = Color.Gray) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Search,
                                    contentDescription = "Search",
                                    tint = accentCyan
                                )
                            },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { onSearchQueryChange("") }) {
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
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    // Sort Order Section
                    Column {
                        Text(
                            text = "Сортировка:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = accentCyan
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            sortFields.forEach { (key, label) ->
                                val isSelected = tempSortField == key
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { tempSortField = key },
                                    label = { Text(text = label, fontSize = 11.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        containerColor = DaggerColors.DarkContainer,
                                        selectedContainerColor = accentCyan,
                                        labelColor = Color.White,
                                        selectedLabelColor = Color.Black
                                    ),
                                    shape = RoundedCornerShape(10.dp)
                                )
                            }
                        }
                    }

                    // Genres Filter Section
                    Column {
                        Text(
                            text = "Жанр:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = accentNeon
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            genres.forEach { (key, label) ->
                                val isSelected = tempGenre == key
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { tempGenre = key },
                                    label = { Text(text = label, fontSize = 11.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        containerColor = DaggerColors.DarkContainer,
                                        selectedContainerColor = accentNeon,
                                        labelColor = Color.White,
                                        selectedLabelColor = Color.Black
                                    ),
                                    shape = RoundedCornerShape(10.dp)
                                )
                            }
                        }
                    }

                    // Year Range Section
                    Column {
                        Text(
                            text = "Год:",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = DaggerColors.AccentGold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            yearRanges.forEach { (key, label) ->
                                val isSelected = tempYearRange == key
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { tempYearRange = key },
                                    label = { Text(text = label, fontSize = 11.sp) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        containerColor = DaggerColors.DarkContainer,
                                        selectedContainerColor = DaggerColors.AccentGold,
                                        labelColor = Color.White,
                                        selectedLabelColor = Color.Black
                                    ),
                                    shape = RoundedCornerShape(10.dp)
                                )
                            }
                        }
                    }

                    // Filter Action Buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                tempGenre = null
                                tempYearRange = null
                                tempSortField = null
                                onResetFilters()
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Сброс", color = Color.White, fontSize = 11.sp)
                        }

                        Button(
                            onClick = { onApplyFilters(tempGenre, tempYearRange, tempSortField) },
                            modifier = Modifier
                                .weight(1f)
                                .height(40.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = accentCyan,
                                contentColor = Color.Black
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Применить", fontWeight = FontWeight.Bold, fontSize = 11.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Dagger 2 Graph Scheme Launcher Footer Button
                    Button(
                        onClick = onOpenDaggerTree,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DaggerColors.AccentOrange,
                            contentColor = Color.Black
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(44.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Dagger 2 Map",
                            modifier = Modifier.height(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Dagger 2 Graph Scheme 🕸️", fontWeight = FontWeight.ExtraBold, fontSize = 11.5.sp)
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                }
            }
        }
    ) {
        content()
    }
}
