package ort.tp3.challenge2.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ort.tp3.challenge2.R
import ort.tp3.challenge2.components.ButtonGeneral
import ort.tp3.challenge2.components.DropdownGeneral
import ort.tp3.challenge2.components.InputGeneral
import ort.tp3.challenge2.ui.theme.BackgroundOrange

@Composable
fun ItemDetailScreen(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundOrange),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = stringResource(id = R.string.item_size),
            style = MaterialTheme.typography.headlineSmall.copy(fontSize = 24.sp),
            color = Color(0xFF201A18)
        )
        Spacer(modifier = Modifier.height(8.dp))

        Box(modifier = Modifier.size(width = 245.dp, height = 56.dp)) {
            DropdownGeneral(
                labelRes = R.string.item_label,
                placeholderRes = R.string.item_placeholder,
                isTransparent = true
            )
        }
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = stringResource(id = R.string.item_count),
            style = MaterialTheme.typography.headlineSmall.copy(fontSize = 24.sp),
            color = Color(0xFF201A18)
        )
        Spacer(modifier = Modifier.height(8.dp))

        Box(modifier = Modifier.size(width = 309.dp, height = 56.dp)) {
            InputGeneral(
                labelRes = R.string.item_label,
                placeholderRes = R.string.item_placeholder,
                iconRes = 0
            )
        }
        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 32.dp, end = 32.dp, bottom = 40.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            ButtonGeneral(textRes = R.string.button_back, onClick = {}, isSecondary = true, modifier = Modifier.width(110.dp))
            ButtonGeneral(textRes = R.string.button_buy, onClick = {}, isSecondary = false, modifier = Modifier.width(110.dp))
        }
    }
}