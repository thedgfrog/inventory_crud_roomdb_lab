package com.example.inventory_app.Respository

import com.example.inventory_app.db.Product
import com.example.inventory_app.db.Product_DAO
import kotlinx.coroutines.flow.Flow

class ProductRespository(private val productDao: Product_DAO) {

    val allProducts: Flow<List<Product>> = productDao.getAllProducts()

    suspend fun insert(product: Product) {
        productDao.insertProduct(product)
    }

    suspend fun update(product: Product) {
        productDao.updateProduct(product)
    }

    suspend fun delete(product: Product) {
        productDao.deleteProduct(product)
    }

    suspend fun deleteById(id: Int) {
        productDao.deleteProductById(id)
    }

    suspend fun deleteAll() {
        productDao.deleteAllProducts()
    }

    suspend fun getById(id: Int): Product? {
        return productDao.getProductById(id)
    }
}
