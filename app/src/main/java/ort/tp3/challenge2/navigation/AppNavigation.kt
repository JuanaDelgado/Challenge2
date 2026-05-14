package ort.tp3.challenge2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import ort.tp3.challenge2.screens.FavouriteScreen
import ort.tp3.challenge2.screens.ItemDetailScreen
import ort.tp3.challenge2.screens.ProfileScreen
import ort.tp3.challenge2.screens.ShopListScreen
import androidx.navigation.compose.composable
import ort.tp3.challenge2.screens.CartScreen
import ort.tp3.challenge2.screens.SearchScreen
import ort.tp3.challenge2.screens.SettingsScreen
import ort.tp3.challenge2.screens.TitleScreen

@Composable
fun AppNavigation(navController: NavHostController){
    NavHost(
        navController = navController,
        startDestination = NavRoutes.ShopList.route
    ) {
        composable(NavRoutes.Title.route) {
            TitleScreen(navController)
        }
        composable(NavRoutes.ShopList.route) {
            ShopListScreen(navController)
        }
        composable(NavRoutes.Favourites.route) {
            FavouriteScreen(navController)
        }
        composable(NavRoutes.Profile.route) {
            ProfileScreen()
        }
        composable(NavRoutes.Settings.route) {
            SettingsScreen()
        }
        composable(NavRoutes.Search.route) {
            CartScreen()
        }
        composable(NavRoutes.Cart.route) {
            SearchScreen()
        }
        composable(NavRoutes.ItemDetails.route) {
            ItemDetailScreen()
        }
    }
}