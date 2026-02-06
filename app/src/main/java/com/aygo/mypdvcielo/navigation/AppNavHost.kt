package com.aygo.mypdvcielo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.aygo.mypdvcielo.data.CieloPaymentRepository
import com.aygo.mypdvcielo.data.orders.OrderManagerController
import com.aygo.mypdvcielo.presentation.feature.checkout.CheckoutScreen
import com.aygo.mypdvcielo.presentation.feature.checkout.CheckoutViewModel
import com.aygo.mypdvcielo.presentation.feature.productlist.ProductListScreen
import com.aygo.mypdvcielo.presentation.feature.productlist.ProductListViewModel

@Composable
fun AppNavHost(
) {
    val context = LocalContext.current
    val productListViewModel: ProductListViewModel = viewModel()
    val checkoutViewModel = viewModel<CheckoutViewModel>() {
        CheckoutViewModel(CieloPaymentRepository(OrderManagerController.getInstance(context)))
    }
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "productList") {
        composable("productList") {
            ProductListScreen(
                productListViewModel = productListViewModel,
                checkoutViewModel = checkoutViewModel,
                onCartClick = { navController.navigate("checkout") }
            )
        }

        composable("checkout") {
            CheckoutScreen(
                checkoutViewModel = checkoutViewModel,
            ) { navController.popBackStack() }
        }
    }
}
