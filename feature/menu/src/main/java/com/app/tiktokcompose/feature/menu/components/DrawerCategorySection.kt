package com.app.tiktokcompose.feature.menu.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.feature.menu.MenuTab

@Composable
fun DrawerCategorySection(
    selectedTab: MenuTab,
    tempCategories: Set<String>,
    onTempCategoriesChange: (Set<String>) -> Unit,
    isCategoryExpanded: Boolean,
    onToggleCategory: () -> Unit
) {
    val glassCard = Color(0xFF141A29).copy(alpha = 0.85f)
    val categories = MenuFilterConstants.categories

    if (selectedTab == MenuTab.COLLECTIONS) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = glassCard),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp,
                pressedElevation = 8.dp
            ),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onToggleCategory() },
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🏷️ Категории коллекций ${
                            if (tempCategories.isNotEmpty()) {
                                "(${tempCategories.size})"
                            } else {
                                ""
                            }
                        }",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = DaggerColors.AccentOrange
                    )
                    Icon(
                        imageVector = if (isCategoryExpanded) {
                            Icons.Default.KeyboardArrowUp
                        } else {
                            Icons.Default.KeyboardArrowDown
                        },
                        contentDescription = null,
                        tint = DaggerColors.AccentOrange
                    )
                }

                AnimatedVisibility(visible = isCategoryExpanded) {
                    Column(
                        modifier = Modifier.padding(top = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        categories.forEach { (key, label) ->
                            val isSelected = tempCategories.contains(key)
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    val newCategories = if (isSelected) {
                                        tempCategories - key
                                    } else {
                                        tempCategories + key
                                    }
                                    onTempCategoriesChange(newCategories)
                                },
                                label = { Text(text = label, fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = Color.Transparent,
                                    selectedContainerColor = DaggerColors.AccentOrange,
                                    labelColor = Color.White,
                                    selectedLabelColor = Color.Black
                                ),
                                elevation = FilterChipDefaults.filterChipElevation(elevation = 2.dp),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }
            }
        }
    }
}
