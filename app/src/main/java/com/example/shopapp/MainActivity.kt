package com.example.shopapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.shopapp.ui.navigation.AppNavHost
import com.example.shopapp.ui.products.ProductsViewModel
import com.example.shopapp.ui.products.ProductsViewModelFactory
import com.example.shopapp.ui.theme.ShopAppTheme

class MainActivity : ComponentActivity() {

    private val authService by lazy { AuthService() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShopAppTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    val vm: ProductsViewModel = viewModel(factory = ProductsViewModelFactory())
                    AppNavHost(
                        navController = navController,
                        authService = authService,
                        productsViewModel = vm
                    )

                }
            }
        }
    }
}
