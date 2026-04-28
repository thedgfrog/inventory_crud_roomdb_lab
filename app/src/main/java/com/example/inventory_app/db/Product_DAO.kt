package com.example.inventory_app.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface Product_DAO {
    // CREATE (Insert 1 product)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product)

    // CREATE (Insert multiple products)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProducts(products: List<Product>)

    // READ (Get all products using Flow)
    @Query("SELECT * FROM Product_tbl")
    fun getAllProducts(): Flow<List<Product>>

    // READ (Get product by id)
    @Query("SELECT * FROM Product_tbl WHERE id = :id")
    suspend fun getProductById(id: Int): Product?

    // UPDATE
    @Update
    suspend fun updateProduct(product: Product)

    // DELETE (delete 1 product)
    @Delete
    suspend fun deleteProduct(product: Product)

    // DELETE (delete by id)
    @Query("DELETE FROM Product_tbl WHERE id = :id")
    suspend fun deleteProductById(id: Int)

    // DELETE (delete all)
    @Query("DELETE FROM Product_tbl")
    suspend fun deleteAllProducts()
}
