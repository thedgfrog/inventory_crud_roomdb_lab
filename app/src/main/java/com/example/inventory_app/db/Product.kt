package com.example.inventory_app.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Product_tbl")
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val product_name: String,
    val product_number: Int,
    val product_price: Double
)
