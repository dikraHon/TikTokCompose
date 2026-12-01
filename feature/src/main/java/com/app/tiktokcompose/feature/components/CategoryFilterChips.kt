package com.app.tiktokcompose.feature.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors

@Composable
fun CategoryFilterChips(
    selectedCategory: String?,
    onCategorySelected: (String?) -> Unit
) {
    val categories = listOf(
        null to "Все",
        "Фильмы" to "Фильмы",
        "Сериалы" to "Сериалы",
        "Онлайн-кинотеатр" to "Онлайн-кинотеатр",
        "Премии" to "Премии",
        "Сборы" to "Сборы"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        categories.forEach { (catKey, catLabel) ->
            val isSelected = selectedCategory == catKey
            FilterChip(
                selected = isSelected,
                onClick = { onCategorySelected(catKey) },
                label = { Text(text = catLabel, fontSize = 12.sp) },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = DaggerColors.DarkContainer,
                    selectedContainerColor = DaggerColors.AccentCyan,
                    labelColor = Color.White,
                    selectedLabelColor = Color.Black
                ),
                shape = RoundedCornerShape(12.dp)
            )
        }
    }
}
