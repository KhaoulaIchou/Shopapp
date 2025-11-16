package com.example.shopapp.data.remote

import com.google.firebase.firestore.QuerySnapshot

class FirestoreRepository(
    private val service: FirestoreService = FirestoreService()
) {

    suspend fun fetchProducts(): QuerySnapshot {
        return service.getProducts()
    }

    suspend fun addProduct(name: String, price: Double) {
        service.addProduct(name, price)
    }
}
