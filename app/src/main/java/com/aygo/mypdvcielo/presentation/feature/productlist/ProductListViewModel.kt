package com.aygo.mypdvcielo.presentation.feature.productlist

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.aygo.mypdvcielo.domain.model.Product
import com.aygo.mypdvcielo.domain.model.products

class ProductListViewModel : ViewModel() {
    var searchText by mutableStateOf("")
        private set

    val allProducts: List<Product> = products

    val filteredProducts: List<Product>
        get() = if (searchText.isBlank()) allProducts
        else allProducts.filter { it.name.contains(searchText.trim(), ignoreCase = true) }

    fun updateSearch(text: String) {
        searchText = text
    }
}