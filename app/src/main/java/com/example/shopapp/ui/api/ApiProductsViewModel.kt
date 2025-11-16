package com.example.shopapp.ui.api

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shopapp.data.network.ApiProduct
import com.example.shopapp.data.network.ApiRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ApiProductsViewModel(
    private val repo: ApiRepository = ApiRepository()
) : ViewModel() {

    private val _products = MutableStateFlow<List<ApiProduct>>(emptyList())
    val products: StateFlow<List<ApiProduct>> = _products

    private val _loading = MutableStateFlow(true)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun loadProducts() {
        viewModelScope.launch {
            try {
                _loading.value = true
                _products.value = repo.getApiProducts()
                _error.value = null
            } catch (e: Exception) {
                _error.value = e.localizedMessage
            } finally {
                _loading.value = false
            }
        }
    }
}
