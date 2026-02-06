package com.aygo.mypdvcielo.presentation.feature.productlist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aygo.mypdvcielo.domain.model.Product
import com.aygo.mypdvcielo.domain.model.products
import com.aygo.mypdvcielo.presentation.component.CartButton
import com.aygo.mypdvcielo.presentation.component.ProductItem
import com.aygo.mypdvcielo.presentation.component.ProductList
import com.aygo.mypdvcielo.presentation.component.SearchTextField
import com.aygo.mypdvcielo.presentation.feature.checkout.CheckoutViewModel
import com.aygo.mypdvcielo.ui.theme.MyPDVCieloTheme

@Composable
fun ProductListScreen(
    productListViewModel: ProductListViewModel,
    checkoutViewModel: CheckoutViewModel,
    onCartClick: () -> Unit,
) {
    val allProduct = productListViewModel.allProducts
    val cartSize = checkoutViewModel.cartItems.size
    val filteredProducts = productListViewModel.filteredProducts


    Scaffold(
        floatingActionButton = {
            CartButton(cartSize, onCartClick)
        },
    ) { innerPadding ->
        ProductListContent(
            products = filteredProducts,
            onSearchClicked = { filter ->
                productListViewModel.updateSearch(filter)
            },
            onProductAdded = { sku ->
                allProduct.find { it.sku == sku }?.let {
                    checkoutViewModel.addProduct(it)
                }
            },
            modifier = Modifier.padding(innerPadding),
        )
    }

}


@Composable
fun ProductListContent(
    products: List<Product>,
    onSearchClicked: (String) -> Unit,
    onProductAdded: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        SearchTextField(onSearchClicked)
        ProductList(products, onProductAdded)
    }

}


