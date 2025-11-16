package com.example.shopapp.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.example.shopapp.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {

    @Query("SELECT * FROM products ORDER BY createdAt DESC")
    fun getAll(): Flow<List<ProductEntity>>

    @Insert
    fun insert(product: ProductEntity): Long

    @Delete
    fun delete(product: ProductEntity): Int

    /*@Transaction
    @Query("DELETE FROM products")
    fun clearAll(): Int*/
}
