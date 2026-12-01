package com.app.tiktokcompose.feature.menu.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.tiktokcompose.core.theme.DaggerColors
import com.app.tiktokcompose.feature.menu.MenuTab

@Composable
fun DrawerMenuTabs(
    selectedTab: MenuTab,
    onSelectTab: (MenuTab) -> Unit
) {
    val accentCyan = DaggerColors.AccentCyan
    val glassCard = Color(0xFF141A29).copy(alpha = 0.75f)

    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = "Разделы:",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        NavigationDrawerItem(
            label = { Text("🎬 Фильмы и Сериалы", fontWeight = FontWeight.Bold) },
            selected = selectedTab == MenuTab.MOVIES,
            onClick = { onSelectTab(MenuTab.MOVIES) },
            colors = NavigationDrawerItemDefaults.colors(
                selectedContainerColor = accentCyan,
                selectedTextColor = Color.Black,
                unselectedContainerColor = glassCard,
                unselectedTextColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp)
        )

        NavigationDrawerItem(
            label = { Text("📚 Коллекции Кино", fontWeight = FontWeight.Bold) },
            selected = selectedTab == MenuTab.COLLECTIONS,
            onClick = { onSelectTab(MenuTab.COLLECTIONS) },
            colors = NavigationDrawerItemDefaults.colors(
                selectedContainerColor = accentCyan,
                selectedTextColor = Color.Black,
                unselectedContainerColor = glassCard,
                unselectedTextColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp)
        )
    }
}
