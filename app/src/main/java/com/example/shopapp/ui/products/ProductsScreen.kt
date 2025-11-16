package com.example.shopapp.ui.products

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shopapp.data.local.entity.ProductEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductsScreen(vm: ProductsViewModel, modifier: Modifier = Modifier) {
    val items by vm.products.collectAsState()
    var title by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }

    Scaffold(topBar = { TopAppBar(title = { Text("Products") }) }) { padding ->
        Column(modifier = modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title") })
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") })
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Price") })
            Spacer(Modifier.height(8.dp))
            Button(onClick = {
                val p = price.toDoubleOrNull() ?: 0.0
                if (title.isNotBlank()) {
                    vm.add(title, if (desc.isBlank()) null else desc, p)
                    title = ""; desc = ""; price = ""
                }
            }) {
                Text("Add product")
            }

            Spacer(Modifier.height(16.dp))
            Divider()
            Spacer(Modifier.height(8.dp))

            if (items.isEmpty()) {
                Text("No products yet")
            } else {
                LazyColumn {
                    items(items) { product: ProductEntity ->
                        ListItem(
                            headlineContent = { Text(product.title) },
                            supportingContent = { Text(product.description ?: "") },
                            trailingContent = { Text("${product.price}") }
                        )
                        Divider()
                    }
                }
            }
        }
    }
}
