package com.example.shopapp.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

data class BottomItem(val route: String, val label: String, val icon: ImageVector)

@Composable
fun BottomBar(nav: NavController) {

    val items = listOf(
        BottomItem("home", "Home", Icons.Default.Home),
        BottomItem("products", "Local", Icons.Default.List),
        BottomItem("api", "API", Icons.Default.Cloud),
        BottomItem("settings", "Settings", Icons.Default.Settings)
    )

    NavigationBar {
        val navBack by nav.currentBackStackEntryAsState()
        val current = navBack?.destination?.route

        items.forEach { item ->
            NavigationBarItem(
                selected = current == item.route,
                onClick = { nav.navigate(item.route) },
                label = { Text(item.label) },
                icon = { Icon(item.icon, null) }
            )
        }
    }
}
