package com.example.shopapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.shopapp.AuthService
import com.example.shopapp.ui.api.ApiProductsScreen
import com.example.shopapp.ui.auth.LoginScreen
import com.example.shopapp.ui.auth.RegisterScreen
import com.example.shopapp.ui.home.HomeScreen
import com.example.shopapp.ui.products.ProductsScreen
import com.example.shopapp.ui.products.ProductsViewModel
import com.example.shopapp.ui.settings.LanguageViewModel
import com.example.shopapp.ui.settings.SettingsScreen

@Composable
fun AppNavHost(nav: NavHostController, modifier: Modifier = Modifier) {

    val authService = AuthService()

    NavHost(
        navController = nav,
        startDestination = "login",
        modifier = modifier
    ) {

        composable("login") {
            LoginScreen(
                authService = authService,
                onLoginSuccess = { nav.navigate("home") },
                onNavigateToRegister = { nav.navigate("register") }
            )
        }

        composable("register") {
            RegisterScreen(
                authService = authService,
                onRegisterSuccess = { nav.navigate("home") },
                onNavigateToLogin = { nav.navigate("login") }
            )
        }



        composable("home") {
            HomeScreen(
                authService = authService,
                onLogout = { nav.navigate("login") },
                onNavigateToProducts = { nav.navigate("products") }
            )
        }


        composable("products") {
            val vm: ProductsViewModel = viewModel()
            ProductsScreen(vm = vm)
        }

        // API PRODUCTS
        composable("api") {
            ApiProductsScreen()
        }


        composable("settings") {
            val vm: LanguageViewModel = viewModel()
            SettingsScreen(vm = vm)
        }
    }
}
