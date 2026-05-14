package ort.tp3.challenge2.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import ort.tp3.challenge2.R
import ort.tp3.challenge2.components.FavouriteItem
import ort.tp3.challenge2.model.Product
import ort.tp3.challenge2.navigation.NavRoutes
import ort.tp3.challenge2.ui.theme.BackgroundOrange
import ort.tp3.challenge2.ui.theme.OrangeBrown

@Composable
fun FavouriteScreen(navController: NavController) {
    val productList = listOf(
        Product(1, R.string.product_name,  R.string.product_price, R.drawable.img_botas),
        Product(2, R.string.product_name,  R.string.product_price, R.drawable.img_botas),
        Product(3, R.string.product_name,  R.string.product_price, R.drawable.img_botas)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundOrange)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally // Centra todo el contenido
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(productList) { index, product ->
                FavouriteItem(product = product, index = index)
            }
        }
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { navController.navigate(NavRoutes.ItemDetails.route) },
            modifier = Modifier
                .width(120.dp)
                .height(44.dp),
            colors = ButtonDefaults.buttonColors(containerColor = OrangeBrown),
            shape = RoundedCornerShape(50)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "+", color = Color.White, fontSize = 20.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Buy", color = Color.White, fontSize = 16.sp)
            }
        }
        Spacer(modifier = Modifier.height(40.dp))
    }
}
