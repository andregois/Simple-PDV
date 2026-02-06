package com.aygo.mypdvcielo.domain.repository

import cielo.sdk.order.payment.PaymentCode
import com.aygo.mypdvcielo.domain.model.PaymentState

interface PaymentRepository {
    suspend fun startPayment(amount: Long, paymentCode: PaymentCode): PaymentState
}
