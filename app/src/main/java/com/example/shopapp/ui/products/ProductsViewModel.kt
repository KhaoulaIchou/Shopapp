package com.example.shopapp.ui.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shopapp.data.local.entity.ProductEntity
import com.example.shopapp.data.repository.ProductRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProductsViewModel(private val repo: ProductRepository) : ViewModel() {

    val products: StateFlow<List<ProductEntity>> =
        repo.getProducts()
            .map { it }
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun add(title: String, desc: String?, price: Double) {
        viewModelScope.launch {
            val p = ProductEntity(title = title, description = desc, price = price)
            repo.addProduct(p)
        }
    }

    fun delete(product: ProductEntity) {
        viewModelScope.launch {
            repo.deleteProduct(product)
        }
    }

}
