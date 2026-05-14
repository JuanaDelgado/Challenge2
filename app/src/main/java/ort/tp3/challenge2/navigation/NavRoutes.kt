package ort.tp3.challenge2.navigation

import android.health.connect.datatypes.ExerciseRoute

sealed class NavRoutes(val route: String){
    object ShopList : NavRoutes("shop_list")
    object Favourites : NavRoutes("favourite_screen")
    object Settings : NavRoutes("settings")
    object Profile : NavRoutes("profile_screen")
    object Title: NavRoutes("title")
    object Search: NavRoutes("search")
    object Cart: NavRoutes("cart")
    object ItemDetails: NavRoutes("item_details")
}