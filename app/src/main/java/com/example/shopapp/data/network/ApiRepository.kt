package com.example.shopapp.data.network

class ApiRepository {
    suspend fun getApiProducts() = RetrofitInstance.api.getProducts()
}
