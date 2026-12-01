package com.app.tiktokcompose.feature.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieFilterBottomSheet(
    sheetState: SheetState,
    initialGenre: String?,
    initialYearRange: String?,
    initialSortField: String?,
    onDismissRequest: () -> Unit,
    onApplyFilters: (genre: String?, yearRange: String?, sortField: String?) -> Unit,
    onResetFilters: () -> Unit
) {
    var selectedGenre by remember { mutableStateOf(initialGenre) }
    var selectedYearRange by remember { mutableStateOf(initialYearRange) }
    var selectedSortField by remember { mutableStateOf(initialSortField) }

    val genres = listOf(
        null to "Все жанры",
        "комедия" to "Комедия",
        "драма" to "Драма",
        "боевик" to "Боевик",
        "триллер" to "Триллер",
        "фантастика" to "Фантастика",
        "ужасы" to "Ужасы",
        "мультфильм" to "Мультфильм",
        "детектив" to "Детектив",
        "криминал" to "Криминал"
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
        "rating.kp" to "По рейтингу (КП)",
        "year" to "По году",
        "name" to "По названию"
    )

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        containerColor = DaggerColors.DarkContainer
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 12.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "⚙️ Фильтры и сортировка",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White
            )

            // Section 1: Sort Field
            Column {
                Text(
                    text = "Сортировка:",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = DaggerColors.AccentCyan
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    sortFields.forEach { (fieldKey, fieldLabel) ->
                        val isSelected = selectedSortField == fieldKey
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedSortField = fieldKey },
                            label = { Text(text = fieldLabel, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = DaggerColors.DarkCardBg,
                                selectedContainerColor = DaggerColors.AccentCyan,
                                labelColor = Color.White,
                                selectedLabelColor = Color.Black
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            // Section 2: Genres
            Column {
                Text(
                    text = "Жанр:",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = DaggerColors.AccentNeon
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    genres.forEach { (genreKey, genreLabel) ->
                        val isSelected = selectedGenre == genreKey
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedGenre = genreKey },
                            label = { Text(text = genreLabel, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = DaggerColors.DarkCardBg,
                                selectedContainerColor = DaggerColors.AccentNeon,
                                labelColor = Color.White,
                                selectedLabelColor = Color.Black
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            // Section 3: Year Ranges
            Column {
                Text(
                    text = "Год выпуска:",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = DaggerColors.AccentGold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    yearRanges.forEach { (rangeKey, rangeLabel) ->
                        val isSelected = selectedYearRange == rangeKey
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedYearRange = rangeKey },
                            label = { Text(text = rangeLabel, fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = DaggerColors.DarkCardBg,
                                selectedContainerColor = DaggerColors.AccentGold,
                                labelColor = Color.White,
                                selectedLabelColor = Color.Black
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Action buttons: Reset & Apply
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = {
                        selectedGenre = null
                        selectedYearRange = null
                        selectedSortField = null
                        onResetFilters()
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(text = "Сбросить", color = Color.White, fontSize = 13.sp)
                }

                Button(
                    onClick = {
                        onApplyFilters(selectedGenre, selectedYearRange, selectedSortField)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DaggerColors.AccentCyan,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(text = "Применить", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
