package com.craftora.app.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.craftora.app.data.CraftoraAppContainer
import com.craftora.app.data.repository.DefaultCraftoraRepository
import com.craftora.app.data.repository.InMemoryBookmarkRepository
import com.craftora.app.data.repository.InMemoryLearningProgressRepository
import com.craftora.app.data.repository.InMemoryUserPreferencesRepository
import com.craftora.app.ui.screens.detail.CraftDetailScreen
import com.craftora.app.ui.screens.home.HomeScreen
import com.craftora.app.ui.screens.home.HomeViewModel
import com.craftora.app.ui.screens.learn.LearnScreen
import com.craftora.app.ui.screens.learn.LearnViewModel
import com.craftora.app.ui.screens.learn.LessonDetailScreen
import com.craftora.app.ui.screens.map.MapScreen
import com.craftora.app.ui.screens.map.MapViewModel
import com.craftora.app.ui.screens.profile.ProfileScreen
import com.craftora.app.ui.screens.profile.ProfileViewModel
import com.craftora.app.ui.screens.saved.SavedScreen
import com.craftora.app.ui.screens.saved.SavedViewModel
import com.craftora.app.ui.screens.splash.SplashScreen

const val SPLASH_ROUTE = "splash"
const val CRAFT_DETAIL_ROUTE = "craft_detail/{craftId}"
const val LESSON_DETAIL_ROUTE = "lesson_detail/{lessonId}"
private const val NAV_TRANSITION_MS = 220
private const val SPLASH_EXIT_MS = 420

fun craftDetailRoute(craftId: String): String = "craft_detail/$craftId"
fun lessonDetailRoute(lessonId: String): String = "lesson_detail/$lessonId"

/**
 * Top-level scaffold hosting the launch splash screen and the five-destination bottom navigation.
 * The splash screen is a launch-only route; the bottom bar contains strictly five destinations.
 */
@Composable
fun CraftoraNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    showSplash: Boolean = true,
    container: CraftoraAppContainer? = null
) {
    val homeRepo = container?.homeRepository ?: DefaultCraftoraRepository()
    val craftCatalogRepo = container?.craftCatalogRepository
    val bookmarkRepo = container?.bookmarkRepository ?: InMemoryBookmarkRepository
    val progressRepo = container?.learningProgressRepository ?: InMemoryLearningProgressRepository
    val prefsRepo = container?.userPreferencesRepository ?: InMemoryUserPreferencesRepository
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = CraftoraDestination.entries.any { it.route == currentRoute }

    val navigateToDestination: (CraftoraDestination) -> Unit = { destination ->
        if (currentRoute != destination.route) {
            navController.navigate(destination.route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            if (showBottomBar) {
                CraftoraBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = navigateToDestination
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .then(
                    if (showBottomBar) {
                        Modifier.padding(innerPadding)
                    } else {
                        Modifier
                    }
                ),
            contentAlignment = Alignment.TopCenter
        ) {
            val startDestination = if (showSplash) SPLASH_ROUTE else CraftoraDestination.HOME.route

            NavHost(
                navController = navController,
                startDestination = startDestination,
                enterTransition = { fadeIn(animationSpec = tween(NAV_TRANSITION_MS)) },
                exitTransition = { fadeOut(animationSpec = tween(NAV_TRANSITION_MS)) },
                popEnterTransition = { fadeIn(animationSpec = tween(NAV_TRANSITION_MS)) },
                popExitTransition = { fadeOut(animationSpec = tween(NAV_TRANSITION_MS)) },
                modifier = if (showBottomBar) {
                    Modifier
                        .fillMaxWidth()
                        .widthIn(max = 720.dp)
                } else {
                    Modifier.fillMaxSize()
                }
            ) {
                composable(
                    route = SPLASH_ROUTE,
                    exitTransition = { fadeOut(animationSpec = tween(SPLASH_EXIT_MS)) }
                ) {
                    SplashScreen(
                        onFinished = {
                            navController.navigate(CraftoraDestination.HOME.route) {
                                popUpTo(SPLASH_ROUTE) { inclusive = true }
                                launchSingleTop = true
                            }
                        }
                    )
                }
                composable(
                    route = CraftoraDestination.HOME.route,
                    enterTransition = { fadeIn(animationSpec = tween(SPLASH_EXIT_MS)) }
                ) {
                    val homeViewModel: HomeViewModel = viewModel {
                        HomeViewModel(repository = homeRepo)
                    }
                    HomeScreen(
                        onOpenLearn = { navigateToDestination(CraftoraDestination.LEARN) },
                        onOpenCraft = { craftId ->
                            navController.navigate(craftDetailRoute(craftId))
                        },
                        viewModel = homeViewModel
                    )
                }
                composable(CraftoraDestination.MAP.route) {
                    val mapViewModel: MapViewModel = viewModel {
                        MapViewModel(craftCatalogRepository = craftCatalogRepo)
                    }
                    MapScreen(
                        onOpenCraft = { craftId ->
                            navController.navigate(craftDetailRoute(craftId))
                        },
                        viewModel = mapViewModel
                    )
                }
                composable(CraftoraDestination.LEARN.route) {
                    val learnViewModel: LearnViewModel = viewModel {
                        LearnViewModel(progressRepository = progressRepo)
                    }
                    LearnScreen(
                        onOpenLessonDetail = { lessonId ->
                            navController.navigate(lessonDetailRoute(lessonId))
                        },
                        viewModel = learnViewModel
                    )
                }
                composable(CraftoraDestination.SAVED.route) {
                    val savedViewModel: SavedViewModel = viewModel {
                        SavedViewModel(bookmarkRepository = bookmarkRepo)
                    }
                    SavedScreen(
                        onOpenCraft = { craftId ->
                            navController.navigate(craftDetailRoute(craftId))
                        },
                        viewModel = savedViewModel
                    )
                }
                composable(CraftoraDestination.PROFILE.route) {
                    val profileViewModel: ProfileViewModel = viewModel {
                        ProfileViewModel(
                            progressRepository = progressRepo,
                            bookmarkRepository = bookmarkRepo,
                            preferencesRepository = prefsRepo
                        )
                    }
                    ProfileScreen(viewModel = profileViewModel)
                }
                composable(
                    route = CRAFT_DETAIL_ROUTE,
                    arguments = listOf(navArgument("craftId") { type = NavType.StringType })
                ) { entry ->
                    val craftId = entry.arguments?.getString("craftId").orEmpty()
                    CraftDetailScreen(
                        craftId = craftId,
                        onBack = { navController.popBackStack() },
                        onOpenCraft = { targetId ->
                            navController.navigate(craftDetailRoute(targetId))
                        },
                        bookmarkRepository = bookmarkRepo
                    )
                }
                composable(
                    route = LESSON_DETAIL_ROUTE,
                    arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                ) { entry ->
                    val lessonId = entry.arguments?.getString("lessonId").orEmpty()
                    LessonDetailScreen(
                        lessonId = lessonId,
                        onBack = { navController.popBackStack() },
                        onNavigateLesson = { nextId ->
                            navController.navigate(lessonDetailRoute(nextId)) {
                                popUpTo(LESSON_DETAIL_ROUTE) { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        progressRepository = progressRepo
                    )
                }
            }
        }
    }
}
