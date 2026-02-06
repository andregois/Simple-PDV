package com.aygo.mypdvcielo.presentation.feature.checkout

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cielo.sdk.order.payment.PaymentCode
import com.aygo.mypdvcielo.domain.model.Product
import com.aygo.mypdvcielo.presentation.component.PaymentStateOverlay
import com.aygo.mypdvcielo.presentation.component.ProductCheckoutItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckoutScreen(
    checkoutViewModel: CheckoutViewModel,
    onBack: () -> Unit,
) {
    val paymentState by checkoutViewModel.paymentState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Checkout") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { innerPadding ->

        Box(modifier = Modifier.fillMaxSize()) {

            CheckoutContent(
                cartItems = checkoutViewModel.cartItems,
                removeItem = checkoutViewModel::removeProduct,
                modifier = Modifier.padding(innerPadding)
            ) {
                checkoutViewModel.pay(500, PaymentCode.CREDITO_AVISTA)
            }

            PaymentStateOverlay(paymentState, checkoutViewModel::clearPaymentState)
        }
    }
}

@Composable
fun CheckoutContent(
    cartItems: SnapshotStateMap<Product, Int>,
    removeItem: (Product) -> Unit,
    modifier: Modifier = Modifier,
    onCheckoutClick: () -> Unit,
) {
    Column(modifier = modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
        ) {
            cartItems.forEach { (product, quantity) ->
                ProductCheckoutItem(product, quantity, removeItem)
            }
        }

        Button(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(16.dp),
            onClick = onCheckoutClick
        ) {
            Text("Checkout")
        }
    }
}



