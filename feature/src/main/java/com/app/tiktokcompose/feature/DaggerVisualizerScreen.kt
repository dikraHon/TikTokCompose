package com.app.tiktokcompose.feature

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.app.tiktokcompose.feature.screens.DaggerTreeSchemeScreen
import com.app.tiktokcompose.feature.screens.GraphNodeNavDestination
import com.app.tiktokcompose.feature.screens.MovieNavDestination
import com.app.tiktokcompose.feature.screens.MoviesListPrimaryScreen
import com.app.tiktokcompose.feature.viewmodel.CollectionsViewModel
import com.app.tiktokcompose.feature.viewmodel.DaggerGraphViewModel
import com.app.tiktokcompose.feature.viewmodel.MoviesViewModel
import com.app.tiktokcompose.navigation.NavRoute

@Composable
fun DaggerVisualizerScreen(
    onBackClick: (() -> Unit)? = null,
    factory: ViewModelProvider.Factory? = null
) {
    val context = LocalContext.current
    val effectiveFactory = factory ?: remember(context) {
        try {
            val appClass = Class.forName("com.app.tiktokcompose.TikTokApplication")
            val instanceField = appClass.getMethod("getInstance").invoke(null)
            val kinoComponent = appClass.getMethod("getKinoComponent").invoke(instanceField)
            val getFactoryMethod = kinoComponent.javaClass.getMethod("getDaggerViewModelFactory")
            getFactoryMethod.invoke(kinoComponent) as ViewModelProvider.Factory
        } catch (_: Exception) {
            null
        }
    }

    val moviesViewModel: MoviesViewModel = if (effectiveFactory != null) {
        viewModel(factory = effectiveFactory)
    } else {
        viewModel()
    }

    val collectionsViewModel: CollectionsViewModel = if (effectiveFactory != null) {
        viewModel(factory = effectiveFactory)
    } else {
        viewModel()
    }

    val graphViewModel: DaggerGraphViewModel = if (effectiveFactory != null) {
        viewModel(factory = effectiveFactory)
    } else {
        viewModel()
    }

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoute.MoviesList
    ) {
        composable<NavRoute.MoviesList> {
            MoviesListPrimaryScreen(
                moviesViewModel = moviesViewModel,
                collectionsViewModel = collectionsViewModel,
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

        composable<NavRoute.DaggerTreeGraph> {
            DaggerTreeSchemeScreen(
                viewModel = graphViewModel,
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

        composable<NavRoute.NodeDetailScreen> { backStackEntry ->
            val route = backStackEntry.toRoute<NavRoute.NodeDetailScreen>()
            GraphNodeNavDestination(
                route = route,
                onClose = { navController.popBackStack() }
            )
        }

        composable<NavRoute.MovieDetailScreen> { backStackEntry ->
            val route = backStackEntry.toRoute<NavRoute.MovieDetailScreen>()
            MovieNavDestination(
                route = route,
                onClose = { navController.popBackStack() }
            )
        }
    }
}
