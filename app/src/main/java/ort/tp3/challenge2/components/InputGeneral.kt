package ort.tp3.challenge2.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ort.tp3.challenge2.ui.theme.BackgroundOrange
import ort.tp3.challenge2.ui.theme.InputBrown
import ort.tp3.challenge2.ui.theme.PlaceholderGray

@Composable
fun InputGeneral(
    labelRes: Int,
    placeholderRes: Int,
    iconRes: Int = 0,
    tintColor: Color = Color.Gray
) {
    var textState by remember { mutableStateOf("") }

    OutlinedTextField(
        value = textState,
        onValueChange = { textState = it },
        label = {
            Text(
                text = stringResource(id = labelRes),
                color = InputBrown,
                style = MaterialTheme.typography.bodySmall
            )
        },
        placeholder = {
            Text(
                text = stringResource(id = placeholderRes),
                color = PlaceholderGray,
                style = MaterialTheme.typography.bodyMedium
            )
        },
        modifier = Modifier
            .fillMaxSize(),
        shape = RoundedCornerShape(4.dp),
        singleLine = true,
        trailingIcon = {
            if (iconRes != 0) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = tintColor
                )
            } else null
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = BackgroundOrange,
            unfocusedContainerColor = BackgroundOrange,
            focusedBorderColor = InputBrown,
            unfocusedBorderColor = InputBrown.copy(alpha = 0.5f),
            focusedTextColor = InputBrown,
            unfocusedTextColor = InputBrown
        )
    )
}