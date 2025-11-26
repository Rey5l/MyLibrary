package com.reysl.mylibrary.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.reysl.mylibrary.ui.screens.addbook.AddBookScreen
import com.reysl.mylibrary.ui.screens.bookdetails.BookDetailsScreen
import com.reysl.mylibrary.ui.screens.home.HomeScreen
import com.reysl.mylibrary.ui.screens.settings.SettingsScreen
import com.reysl.mylibrary.ui.screens.statistics.StatisticsScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddBook : Screen("add_book")
    object Statistics : Screen("statistics")
    object Settings : Screen("settings")
    data class BookDetails(val id: Long = -1) : Screen("book_details/{id}") {
        fun createRoute(id: Long) = "book_details/$id"
    }
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToAddBook = { navController.navigate(Screen.AddBook.route) },
                onNavigateToBookDetails = { id -> 
                    navController.navigate(Screen.BookDetails(id).createRoute(id))
                },
                onNavigateToStatistics = { navController.navigate(Screen.Statistics.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        
        composable(Screen.AddBook.route) {
            AddBookScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable("book_details/{id}") { backStackEntry ->
            val bookId = backStackEntry.arguments?.getString("id")?.toLongOrNull() ?: -1L
            BookDetailsScreen(
                bookId = bookId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Statistics.route) {
            StatisticsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

