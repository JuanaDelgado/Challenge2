package ort.tp3.challenge2.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import ort.tp3.challenge2.R
import ort.tp3.challenge2.components.InputGeneral
import ort.tp3.challenge2.ui.theme.BackgroundOrange
import ort.tp3.challenge2.ui.theme.PlaceholderGray


@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundOrange)
            .padding(horizontal = 24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        Box(contentAlignment = Alignment.BottomEnd) {
            Image(
                painter = painterResource(id = R.drawable.img_profile),
                contentDescription = null,
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
            )
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(Color(0xFFF09346), CircleShape)
                    .padding(6.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_pencil),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = stringResource(id = R.string.profile_nombre),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Text(
            text = stringResource(id = R.string.profile_profesion),
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray // Un marrón un poco más suave
        )
        Spacer(modifier = Modifier.height(32.dp))

        InputGeneral(R.string.label_email, R.string.placeholder_email, R.drawable.ic_email, tintColor = PlaceholderGray)
        InputGeneral(R.string.label_phone, R.string.placeholder_phone, R.drawable.ic_phone, tintColor = PlaceholderGray)
        InputGeneral(R.string.label_web, R.string.placeholder_web, R.drawable.ic_configuration, tintColor = PlaceholderGray)
        InputGeneral(R.string.label_password, R.string.placeholder_password, R.drawable.ic_password, tintColor = PlaceholderGray)
        Spacer(modifier = Modifier.height(40.dp))
    }
}


