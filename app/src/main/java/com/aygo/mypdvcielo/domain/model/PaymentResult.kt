package com.aygo.mypdvcielo.domain.model

data class PaymentResult(
    val transactionId: String,
    val nsu: String,
    val authorizationCode: String,
    val amount: Long
)

sealed class PaymentState {
    object Idle : PaymentState()
    object Loading : PaymentState()
    object Success : PaymentState()
    data class Error(val message: String) : PaymentState()
    object Cancelled : PaymentState()
}