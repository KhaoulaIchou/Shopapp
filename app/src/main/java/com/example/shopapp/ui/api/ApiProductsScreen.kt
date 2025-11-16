package com.example.shopapp.ui.api

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@Composable
fun ApiProductsScreen(vm: ApiProductsViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {

    val products by vm.products.collectAsState()
    val loading by vm.loading.collectAsState()
    val error by vm.error.collectAsState()

    LaunchedEffect(Unit) { vm.loadProducts() }

    when {
        loading -> CircularProgressIndicator()
        error != null -> Text("Error: $error")
        products.isEmpty() -> Text("Aucun produit.")
        else -> LazyColumn {
            items(products) { p ->
                ApiProductsItem(product = p)
            }
        }
    }
}
