package com.example.inventory_app.giaodien

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.inventory_app.db.Product

@Composable
fun Product_Screen(
    products: List<Product>,
    onAdd: (Product) -> Unit,
    onUpdate: (Product) -> Unit,
    onDelete: (Product) -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf("") }
    var number by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var selectedProduct by remember { mutableStateOf<Product?>(null) }
    
    // State để theo dõi việc kiểm tra lỗi
    var showError by remember { mutableStateOf(false) }

    Column(modifier = modifier.padding(16.dp)) {

        Text("Inventory Manager", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        // NAME
        OutlinedTextField(
            value = name,
            onValueChange = { name = it; showError = false },
            label = { Text("Product Name *") },
            isError = showError && name.isBlank(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // QUANTITY
        OutlinedTextField(
            value = number,
            onValueChange = { number = it; showError = false },
            label = { Text("Quantity *") },
            isError = showError && (number.isBlank() || number.toIntOrNull() == null),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // PRICE
        OutlinedTextField(
            value = price,
            onValueChange = { price = it; showError = false },
            label = { Text("Price *") },
            isError = showError && (price.isBlank() || price.toDoubleOrNull() == null),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        if (showError) {
            Text(
                text = "Vui lòng nhập đầy đủ và đúng định dạng các trường có dấu *",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row {
            Button(
                modifier = Modifier.weight(1f),
                onClick = {
                    val n = number.toIntOrNull()
                    val p = price.toDoubleOrNull()
                    
                    if (name.isNotBlank() && n != null && p != null) {
                        onAdd(
                            Product(
                                product_name = name,
                                product_number = n,
                                product_price = p
                            )
                        )
                        name = ""; number = ""; price = ""; showError = false
                    } else {
                        showError = true
                    }
                }
            ) {
                Text("Add")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                modifier = Modifier.weight(1f),
                onClick = {
                    selectedProduct?.let {
                        val n = number.toIntOrNull()
                        val p = price.toDoubleOrNull()

                        if (name.isNotBlank() && n != null && p != null) {
                            onUpdate(
                                it.copy(
                                    product_name = name,
                                    product_number = n,
                                    product_price = p
                                )
                            )
                            selectedProduct = null
                            name = ""; number = ""; price = ""; showError = false
                        } else {
                            showError = true
                        }
                    }
                },
                enabled = selectedProduct != null
            ) {
                Text("Update")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(8.dp))

        // LIST
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(products) { product ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            selectedProduct = product
                            name = product.product_name
                            number = product.product_number.toString()
                            price = product.product_price.toString()
                            showError = false
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(product.product_name, style = MaterialTheme.typography.titleMedium)
                            Text("Qty: ${product.product_number}", style = MaterialTheme.typography.bodySmall)
                            Text("Price: ${product.product_price}", style = MaterialTheme.typography.bodySmall)
                        }

                        IconButton(onClick = {
                            onDelete(product)
                            if (selectedProduct?.id == product.id) {
                                selectedProduct = null
                                name = ""; number = ""; price = ""
                            }
                        }) {
                            Text("X", color = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }
    }
}
