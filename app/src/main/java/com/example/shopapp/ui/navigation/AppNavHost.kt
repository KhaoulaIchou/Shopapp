package com.example.shopapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.shopapp.AuthService
import com.example.shopapp.ui.auth.LoginScreen
import com.example.shopapp.ui.auth.RegisterScreen
import com.example.shopapp.ui.home.HomeScreen
import com.example.shopapp.ui.products.ProductsScreen
import com.example.shopapp.ui.products.ProductsViewModel

@Composable
fun AppNavHost(
    navController: NavHostController,
    authService: AuthService,
    productsViewModel: ProductsViewModel
) {
    NavHost(
        navController,
        startDestination = if (authService.getCurrentUser() != null) "home" else "login"
    ) {
        composable("login") {
            LoginScreen(
                authService,
                onLoginSuccess = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onNavigateToRegister = { navController.navigate("register") }
            )
        }

        composable("register") {
            RegisterScreen(
                authService,
                onRegisterSuccess = {
                    navController.navigate("home") {
                        popUpTo("register") { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.navigate("login") }
            )
        }

        composable("home") {
            HomeScreen(
                authService = authService,
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onNavigateToProducts = { navController.navigate("products") }
            )
        }

        composable("products") {
            ProductsScreen(vm = productsViewModel)
        }
    }
}
