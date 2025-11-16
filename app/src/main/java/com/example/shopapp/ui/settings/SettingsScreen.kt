package com.example.shopapp.ui.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Modifier


@Composable
fun SettingsScreen(vm: LanguageViewModel) {

    val lang by vm.language.collectAsState()

    Column(Modifier.padding(16.dp)) {
        Text("Langue actuelle : $lang")

        Row {
            Button(onClick = { vm.setLanguage("fr") }) {
                Text("Français")
            }
            Spacer(Modifier.width(16.dp))
            Button(onClick = { vm.setLanguage("en") }) {
                Text("English")
            }
        }
    }
}
