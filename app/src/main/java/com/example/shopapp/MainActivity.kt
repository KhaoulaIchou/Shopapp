package com.example.shopapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.navigation.compose.rememberNavController
import com.example.shopapp.ui.navigation.AppNavHost
import com.example.shopapp.ui.navigation.BottomBar
import com.example.shopapp.ui.theme.ShopAppTheme
import androidx.compose.ui.Modifier


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ShopAppTheme {

                val nav = rememberNavController()
                val snackbarHostState = SnackbarHostState()

                Scaffold(
                    bottomBar = { BottomBar(nav) },
                    snackbarHost = { SnackbarHost(snackbarHostState) }
                ) { padding ->
                    AppNavHost(nav, Modifier.padding(padding))
                }
            }
        }
    }
}
