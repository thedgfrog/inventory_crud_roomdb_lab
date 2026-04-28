package com.example.inventory_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.inventory_app.giaodien.Product_Screen
import com.example.inventory_app.ui.theme.Inventory_AppTheme
import com.example.inventory_app.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: ProductViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Inventory_AppTheme {
                val products by viewModel.allProducts.collectAsState()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Product_Screen(
                        products = products,
                        onAdd = { viewModel.insertProduct(it) },
                        onUpdate = { viewModel.updateProduct(it) },
                        onDelete = { viewModel.deleteProduct(it) },
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
