package com.aygo.mypdvcielo.data

import cielo.orders.domain.CheckoutRequest
import cielo.orders.domain.Order
import cielo.sdk.order.payment.PaymentCode
import cielo.sdk.order.payment.PaymentError
import cielo.sdk.order.payment.PaymentListener
import com.aygo.mypdvcielo.data.orders.OrderManagerController
import com.aygo.mypdvcielo.domain.model.PaymentState

class CieloPaymentRepository(
    private val orderManagerController: OrderManagerController
) {

    suspend fun pay(
        amount: Long,
        paymentCode: PaymentCode,
        onResult: (PaymentState) -> Unit
    ) {
        if (!orderManagerController.isServiceBound()) {
            onResult(PaymentState.Error("Serviço da Cielo indisponível"))
            return
        }

        val order = orderManagerController.createDraftOrder("PEDIDO_CART")

        order!!.addItem(
            "CART", "Pagamento", amount, 1, "EACH"
        )

        orderManagerController.placeOrder(order)

        val request = CheckoutRequest.Builder()
            .orderId(order.id)
            .paymentCode(paymentCode)
            .build()

        orderManagerController.checkout(request, object : PaymentListener {

            override fun onStart() {
                onResult(PaymentState.Loading)
            }

            override fun onPayment(order: Order) {
                orderManagerController.updateOrder(order)
                onResult(PaymentState.Success)
            }

            override fun onCancel() {
                onResult(PaymentState.Cancelled)
            }

            override fun onError(error: PaymentError) {
                onResult(
                    PaymentState.Error(
                        error.description ?: "Erro no pagamento"
                    )
                )
            }
        })
    }
}
