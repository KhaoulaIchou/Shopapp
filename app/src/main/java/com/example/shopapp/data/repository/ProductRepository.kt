package com.example.shopapp.data.repository

import com.example.shopapp.data.local.dao.ProductDao
import com.example.shopapp.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

class ProductRepository(private val dao: ProductDao) {
    fun getProducts(): Flow<List<ProductEntity>> = dao.getAll()
    suspend fun addProduct(product: ProductEntity) = dao.insert(product)
    suspend fun deleteProduct(product: ProductEntity) = dao.delete(product)
    //suspend fun clearAll() = dao.clearAll()
}
