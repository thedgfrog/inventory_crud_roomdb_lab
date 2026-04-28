package com.example.inventory_app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventory_app.Respository.ProductRespository
import com.example.inventory_app.db.Inventory_DB
import com.example.inventory_app.db.Product
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProductViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProductRespository
    val allProducts: StateFlow<List<Product>>

    init {
        val productDao = Inventory_DB.getDatabase(application).productDao()
        repository = ProductRespository(productDao)
        
        // Chuyển đổi Flow từ Repository thành StateFlow để UI dễ dàng quan sát
        allProducts = repository.allProducts
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )
    }

    fun insertProduct(product: Product) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(product)
    }

    fun updateProduct(product: Product) = viewModelScope.launch(Dispatchers.IO) {
        repository.update(product)
    }

    fun deleteProduct(product: Product) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(product)
    }

    fun deleteProductById(id: Int) = viewModelScope.launch(Dispatchers.IO) {
        repository.deleteById(id)
    }

    fun deleteAllProducts() = viewModelScope.launch(Dispatchers.IO) {
        repository.deleteAll()
    }
}
