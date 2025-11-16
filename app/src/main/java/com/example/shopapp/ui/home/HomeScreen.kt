package com.example.shopapp.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shopapp.AuthService

@Composable
fun HomeScreen(
    authService: AuthService,
    onLogout: () -> Unit,
    onNavigateToProducts: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Welcome ${authService.getCurrentUser()?.email ?: "User"}!")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onNavigateToProducts) {
            Text("Go to Products")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            authService.logout()
            onLogout()
        }) {
            Text("Logout")
        }
    }
}
