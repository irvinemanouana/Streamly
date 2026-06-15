package fr.nocapp.streamly.core.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import fr.nocapp.streamly.core.ui.component.StreamlyBottomNavBar
import fr.nocapp.streamly.features.browse.presentation.screen.BrowseScreen
import fr.nocapp.streamly.features.detail.presentation.screen.DetailScreen
import fr.nocapp.streamly.features.home.presentation.screen.HomeScreen
import fr.nocapp.streamly.features.mylist.presentation.screen.MyListScreen
import fr.nocapp.streamly.features.profile.presentation.screen.ProfileScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backstackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backstackEntry?.destination

    val showBottomBar = currentDestination?.let { dest ->
        listOf(Screen.Home, Screen.Browse, Screen.MyList, Screen.Profile).any {
            dest.hasRoute(it::class)
        }
    } ?: true

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                StreamlyBottomNavBar(
                    currentDestination = currentDestination,
                    onNavigate = { screen ->
                        navController.navigate(screen) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<Screen.Home> {
                HomeScreen(
                    onAnimeClick = { animeId ->
                        navController.navigate(Screen.Detail(animeId))
                    }
                )
            }
            composable<Screen.Browse> {
                BrowseScreen(
                    onAnimeClick = { animeId ->
                        navController.navigate(Screen.Detail(animeId))
                    }
                )
            }
            composable<Screen.MyList> {
                MyListScreen()
            }
            composable<Screen.Profile> {
                ProfileScreen()
            }
            composable<Screen.Detail> { backStackEntry ->
                val animeId = backStackEntry.toRoute<Screen.Detail>().animeId
                DetailScreen(
                    animeId = animeId,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}