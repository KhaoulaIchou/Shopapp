package com.example.shopapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.shopapp.ui.api.ApiProductsScreen
import com.example.shopapp.ui.auth.LoginScreen
import com.example.shopapp.ui.auth.RegisterScreen
import com.example.shopapp.ui.home.HomeScreen
import com.example.shopapp.ui.products.ProductsScreen
import com.example.shopapp.ui.settings.LanguageViewModel
import com.example.shopapp.ui.settings.SettingsScreen

@Composable
fun AppNavHost(nav: NavHostController, modifier: Modifier = Modifier) {

    NavHost(
        navController = nav,
        startDestination = "login",
        modifier = modifier
    ) {

        composable("login") { LoginScreen(nav) }
        composable("register") { RegisterScreen(nav) }

        composable("home") { HomeScreen() }

        composable("products") { ProductsScreen() }

        composable("api") { ApiProductsScreen() }

        composable("settings") {
            val vm = androidx.lifecycle.viewmodel.compose.viewModel<LanguageViewModel>()
            SettingsScreen(vm)
        }
    }
}
