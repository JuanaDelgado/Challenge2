package ort.tp3.challenge2.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ort.tp3.challenge2.ui.theme.OrangeBrown

@Composable
fun ButtonGeneral(
    textRes: Int,
    onClick: () -> Unit,
    isSecondary: Boolean = false,
    modifier: Modifier = Modifier
){
    Button(
        onClick = onClick,
        modifier = modifier.height(45.dp),
        shape = RoundedCornerShape(25.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSecondary) Color.Transparent else OrangeBrown,
            contentColor = if (isSecondary) OrangeBrown else Color.White
        ),
        border = if (isSecondary) BorderStroke(1.dp, OrangeBrown) else null
    ) {
        Text(
            text = stringResource(id = textRes),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold
        )
    }
}