package com.aygo.mypdvcielo.presentation.feature.checkout

import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cielo.sdk.order.payment.PaymentCode
import com.aygo.mypdvcielo.data.CieloPaymentRepository
import com.aygo.mypdvcielo.domain.model.PaymentState
import com.aygo.mypdvcielo.domain.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CheckoutViewModel(private val paymentRepository: CieloPaymentRepository) : ViewModel() {
    private val _cartItems = mutableStateMapOf<Product, Int>()
    val cartItems: SnapshotStateMap<Product, Int> = _cartItems

    private val _paymentState = MutableStateFlow<PaymentState>(PaymentState.Idle)
    val paymentState = _paymentState.asStateFlow()

    fun addProduct(product: Product) {
        _cartItems[product] = (_cartItems[product] ?: 0) + 1
    }

    fun removeProduct(product: Product) {
        val current = _cartItems[product] ?: return
        if (current > 1) {
            _cartItems[product] = current - 1
        } else {
            _cartItems.remove(product)
        }
    }

    fun pay(totalAmount: Long, paymentCode: PaymentCode) {
        viewModelScope.launch {
            paymentRepository.pay(
                amount = totalAmount,
                paymentCode = paymentCode
            ) { state ->
                _paymentState.value = state
            }
        }
    }

    fun clearPaymentState() {
        _paymentState.value = PaymentState.Idle
    }

}