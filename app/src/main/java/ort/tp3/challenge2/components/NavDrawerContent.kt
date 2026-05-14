package ort.tp3.challenge2.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ort.tp3.challenge2.R
import ort.tp3.challenge2.navigation.NavRoutes
import ort.tp3.challenge2.ui.theme.BackgroundOrange

@Composable
fun NavDrawerContent (
    currentRoute: String?,
    onItemClick: (String) -> Unit
){
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .width(300.dp)
            .background(BackgroundOrange)
            .padding(24.dp)
    ) {

        Text(
            text = stringResource(id = R.string.title),
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier
                .padding(vertical = 16.dp)
                .clickable { onItemClick(NavRoutes.Title.route) }
        )

        Text(
            text = stringResource(id = R.string.section_header),
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(bottom = 14.dp)
        )

        DrawerItem(
            label = stringResource(id = R.string.shop_list),
            iconRes = R.drawable.ic_circle_marron,
            isSelected = currentRoute == NavRoutes.ShopList.route,
            onClick = { onItemClick(NavRoutes.ShopList.route) }
        )

        DrawerItem(
            label = stringResource(id = R.string.favourites),
            iconRes = R.drawable.ic_triangulo,
            badge = "3",
            isSelected = currentRoute == NavRoutes.Favourites.route,
            onClick = { onItemClick(NavRoutes.Favourites.route) }
        )

        DrawerItem(
            label = stringResource(id = R.string.profile),
            iconRes = R.drawable.ic_cuadrado,
            isSelected = currentRoute == NavRoutes.Profile.route,
            onClick = { onItemClick(NavRoutes.Profile.route) }
        )

        DrawerItem(
            label = stringResource(id = R.string.settings),
            iconRes = R.drawable.ic_pentagono,
            isSelected = currentRoute == NavRoutes.Settings.route,
            onClick = { onItemClick(NavRoutes.Settings.route) }
        )
    }
}


