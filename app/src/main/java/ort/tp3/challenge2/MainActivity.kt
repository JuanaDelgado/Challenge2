package ort.tp3.challenge2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import ort.tp3.challenge2.components.MyFooter
import ort.tp3.challenge2.components.MyHeader
import ort.tp3.challenge2.components.NavDrawerContent
import ort.tp3.challenge2.navigation.AppNavigation
import kotlinx.coroutines.launch
import ort.tp3.challenge2.navigation.NavRoutes
import ort.tp3.challenge2.ui.theme.BackgroundOrange

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
            val scope = rememberCoroutineScope()

            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            ModalNavigationDrawer(
                drawerState = drawerState,
                drawerContent = {
                    ModalDrawerSheet (
                        drawerContainerColor = BackgroundOrange,
                        drawerTonalElevation = 0.dp,
                    ){

                        NavDrawerContent(
                            currentRoute = currentRoute,
                            onItemClick = { route ->
                                scope.launch { drawerState.close() }
                                navController.navigate(route) {
                                    popUpTo(navController.graph.startDestinationId)
                                    launchSingleTop = true
                                }
                            }
                        )
                    }
                }
            ) {
                Scaffold(
                    containerColor = BackgroundOrange,
                    topBar = {
                        MyHeader(
                            title = when(currentRoute){
                                NavRoutes.Title.route -> "Title"
                                NavRoutes.ShopList.route -> "Shop List"
                                NavRoutes.Search.route -> "Search"
                                NavRoutes.Cart.route -> "Cart"
                                NavRoutes.Settings.route -> "Settings"
                                NavRoutes.Favourites.route -> "Favourites"
                                NavRoutes.Profile.route -> "Profile"
                                NavRoutes.ItemDetails.route -> "Leather boots"
                                else -> "App"
                            },
                            onMenuClick = {
                                scope.launch { drawerState.open() }
                            }
                        )
                    },
                    bottomBar = { MyFooter(
                        currentRoute = currentRoute,
                        onTabClick = { route -> navController.navigate(route) {
                            popUpTo(navController.graph.startDestinationId){
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                        }
                    )
                    }
                ) { paddingValues ->
                    Box(modifier = Modifier.padding(paddingValues)) {
                        AppNavigation(navController = navController)
                    }
                }
            }
        }
    }
}