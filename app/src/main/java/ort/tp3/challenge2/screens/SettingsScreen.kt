package ort.tp3.challenge2.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ort.tp3.challenge2.R
import ort.tp3.challenge2.components.SettingsRowItem
import ort.tp3.challenge2.components.SettingsRowSwitch
import ort.tp3.challenge2.components.SettingsSectionTitle
import ort.tp3.challenge2.ui.theme.BackgroundOrange

@Composable
fun SettingsScreen(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundOrange) // Tu color de fondo
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        SettingsSectionTitle(stringResource(id = R.string.account_settings))

        SettingsRowItem(
            label = stringResource(id = R.string.edit_profile),
            hasArrow = true
        )
        SettingsRowItem(
            label = stringResource(id = R.string.password),
            hasArrow = true
        )

        SettingsRowSwitch(
            label = stringResource(id = R.string.notifications),
            initialState = true
        )
        SettingsRowSwitch(
            label = stringResource(id = R.string.dark_mode),
            initialState = false
        )
        Spacer(modifier = Modifier.height(24.dp))

        SettingsSectionTitle(stringResource(id = R.string.more), hasArrow = true)

        SettingsRowItem(
            label = stringResource(id = R.string.about_us),
            hasArrow = true
        )
        SettingsRowItem(
            label = stringResource(id = R.string.policy),
            hasArrow = true
        )
        SettingsRowItem(
            label = stringResource(id = R.string.terms_conditions),
            hasArrow = false
        )
    }
}