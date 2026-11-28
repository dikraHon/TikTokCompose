package com.app.daggervisualizer.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.app.daggervisualizer.ui.navigation.NavRoute
import com.app.daggervisualizer.ui.screens.DaggerTreeSchemeScreen
import com.app.daggervisualizer.ui.screens.GraphNodeNavDestination
import com.app.daggervisualizer.ui.screens.MovieNavDestination
import com.app.daggervisualizer.ui.screens.MoviesListPrimaryScreen

@Composable
fun DaggerVisualizerScreen(
    onBackClick: (() -> Unit)? = null,
    factory: androidx.lifecycle.ViewModelProvider.Factory? = null
) {
    val context = LocalContext.current
    val effectiveFactory = factory ?: remember(context) {
        try {
            val appClass = Class.forName("com.app.tiktokcompose.TikTokApplication")
            val instanceField = appClass.getMethod("getInstance").invoke(null)
            val kinoComponent = appClass.getMethod("getKinoComponent").invoke(instanceField)
            val getFactoryMethod = kinoComponent.javaClass.getMethod("getDaggerViewModelFactory")
            getFactoryMethod.invoke(kinoComponent) as androidx.lifecycle.ViewModelProvider.Factory
        } catch (_: Exception) {
            null
        }
    }

    val viewModel: DaggerVisualizerViewModel = if (effectiveFactory != null) {
        viewModel(factory = effectiveFactory)
    } else {
        viewModel()
    }

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoute.MoviesList
    ) {
        // 1. Primary Screen: Movies Catalog
        composable<NavRoute.MoviesList> {
            MoviesListPrimaryScreen(
                viewModel = viewModel,
                onOpenDaggerTree = { navController.navigate(NavRoute.DaggerTreeGraph) },
                onMovieClick = { movie ->
                    navController.navigate(
                        NavRoute.MovieDetailScreen(
                            movieId = movie.id,
                            name = movie.name ?: movie.alternativeName ?: "Movie",
                            year = movie.year ?: 0,
                            kpRating = (movie.rating?.kp ?: 0.0).toFloat(),
                            posterUrl = movie.poster?.url ?: movie.poster?.previewUrl ?: "",
                            genres = movie.genres?.mapNotNull { it.name }?.joinToString() ?: ""
                        )
                    )
                }
            )
        }

        // 2. Dagger Tree Scheme Screen
        composable<NavRoute.DaggerTreeGraph> {
            DaggerTreeSchemeScreen(
                viewModel = viewModel,
                onBackToMovies = { navController.popBackStack() },
                onNodeClick = { node ->
                    navController.navigate(
                        NavRoute.NodeDetailScreen(
                            nodeId = node.id,
                            nodeName = node.name,
                            annotation = node.annotation,
                            description = node.description,
                            detailedExplanation = node.detailedExplanation,
                            generatedCodeSnippet = node.generatedCodeSnippet,
                            createdAddress = node.createdAddress,
                            isCreated = node.isCreated
                        )
                    )
                }
            )
        }

        // 3. Node Detail Screen
        composable<NavRoute.NodeDetailScreen> { backStackEntry ->
            val route = backStackEntry.toRoute<NavRoute.NodeDetailScreen>()
            GraphNodeNavDestination(
                route = route,
                onClose = { navController.popBackStack() }
            )
        }

        // 4. Movie Detail Screen
        composable<NavRoute.MovieDetailScreen> { backStackEntry ->
            val route = backStackEntry.toRoute<NavRoute.MovieDetailScreen>()
            MovieNavDestination(
                route = route,
                onClose = { navController.popBackStack() }
            )
        }
    }
}
