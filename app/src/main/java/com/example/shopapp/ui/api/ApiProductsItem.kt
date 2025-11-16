package com.example.shopapp.ui.api

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.shopapp.data.network.ApiProduct

@Composable
fun ApiProductsItem(product: ApiProduct) {
    Card(
        Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Row(Modifier.padding(8.dp)) {
            AsyncImage(
                model = product.image,
                contentDescription = null,
                modifier = Modifier.size(64.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(product.title, style = MaterialTheme.typography.titleMedium)
                Text("${product.price} $", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
