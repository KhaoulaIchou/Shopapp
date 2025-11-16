package com.example.shopapp.data.remote

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreService {

    private val db = FirebaseFirestore.getInstance()

    suspend fun getProducts() =
        db.collection("products").get().await()

    suspend fun addProduct(name: String, price: Double) {
        val data = hashMapOf(
            "name" to name,
            "price" to price
        )
        db.collection("products").add(data).await()
    }
}
