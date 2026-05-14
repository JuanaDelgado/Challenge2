package ort.tp3.challenge2.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ort.tp3.challenge2.R
import ort.tp3.challenge2.navigation.NavRoutes

@Composable
fun MyFooter(
    currentRoute: String?,
    onTabClick: (String) -> Unit
) {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 0.dp
    ) {
        val items = listOf(
            NavigationItem(NavRoutes.ShopList.route, R.drawable.ic_home, stringResource(id = R.string.footer_product)),
            NavigationItem(NavRoutes.Search.route, R.drawable.ic_search, stringResource(id = R.string.footer_search)),
            NavigationItem(NavRoutes.ShopList.route, R.drawable.ic_shop, stringResource(id = R.string.footer_shop)),
            NavigationItem(NavRoutes.Cart.route, R.drawable.ic_bag, stringResource(id = R.string.footer_cart)),
            NavigationItem(NavRoutes.Profile.route, R.drawable.ic_user, stringResource(id = R.string.footer_profile))
        )

        items.forEach { item ->
            val isSelected = currentRoute == item.route

            NavigationBarItem(
                selected = isSelected,
                onClick = { onTabClick(item.route) },
                label = {
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isSelected) Color(0xFFA64D32) else Color.Gray
                    )
                },
                icon = {
                    Icon(
                        painter = painterResource(id = item.iconRes),
                        contentDescription = item.label,
                        modifier = Modifier.size(24.dp),
                        tint = if (isSelected) Color(0xFFA64D32) else Color.Gray
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color(0xFFF5F5F5)
                )
            )
        }
    }
}

data class NavigationItem(
    val route: String,
    val iconRes: Int,
    val label: String
)