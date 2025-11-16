package com.example.shopapp.data.network

import retrofit2.http.GET

interface ApiService {

    @GET("products")
    suspend fun getProducts(): List<ApiProduct>
}
