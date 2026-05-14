package ort.tp3.challenge2.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import ort.tp3.challenge2.R
import ort.tp3.challenge2.components.ShopItem
import ort.tp3.challenge2.model.Product
import ort.tp3.challenge2.navigation.NavRoutes
import ort.tp3.challenge2.ui.theme.BackgroundOrange

@Composable
fun ShopListScreen(navController: NavController){
    val shopProducts = listOf(
        Product(1, R.string.product_name, R.string.product_price, R.drawable.img_botas),
        Product(2, R.string.product_name, R.string.product_price, R.drawable.img_botas),
        Product(2, R.string.product_name, R.string.product_price, R.drawable.img_botas)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundOrange)
            .padding(horizontal = 30.dp)
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxSize(),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(shopProducts) { product ->
                ShopItem(
                    product = product,
                    navController = navController,
                    onBuyClick = {
                        navController.navigate(NavRoutes.Favourites.route)
                    }
                )
            }
        }
    }
}