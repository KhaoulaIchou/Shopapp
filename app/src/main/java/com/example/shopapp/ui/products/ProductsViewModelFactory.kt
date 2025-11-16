package com.example.shopapp.ui.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.shopapp.ShopApp
import com.example.shopapp.data.repository.ProductRepository

class ProductsViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val dao = ShopApp.database.productDao()
        val repo = ProductRepository(dao)
        @Suppress("UNCHECKED_CAST")
        return ProductsViewModel(repo) as T
    }
}
