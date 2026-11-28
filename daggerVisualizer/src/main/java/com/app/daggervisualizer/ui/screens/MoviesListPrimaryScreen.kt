package com.app.daggervisualizer.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.app.daggervisualizer.data.model.MovieDto
import com.app.daggervisualizer.ui.DaggerVisualizerViewModel
import com.app.daggervisualizer.ui.components.LiveMoviesTab
import com.app.daggervisualizer.ui.theme.DaggerColors

@Composable
fun MoviesListPrimaryScreen(
    viewModel: DaggerVisualizerViewModel,
    onOpenDaggerTree: () -> Unit,
    onMovieClick: (MovieDto) -> Unit
) {
    val darkBg = DaggerColors.DarkBg
    val accentNeon = DaggerColors.AccentNeon
    val accentCyan = DaggerColors.AccentCyan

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
                        .padding(horizontal = screenPadding, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "🎬 Movie Catalog Live",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Dagger 2 Clean Architecture • api.poiskkino.dev",
                            style = MaterialTheme.typography.bodySmall,
                            color = accentCyan
                        )
                    }

                    Card(
                        colors = CardDefaults.cardColors(containerColor = DaggerColors.DarkContainer),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(accentNeon)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "DAGGER INJECTED",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }

                LiveMoviesTab(
                    viewModel = viewModel,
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
