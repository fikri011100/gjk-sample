package com.example.gojeksamplle.transaction.domain.model

data class PaymentDetail(
    val label: String,
    val amount: Long,
    val type: PaymentType
)

enum class PaymentType {
    FARE,
    SERVICE_FEE,
    TOLL,
    DISCOUNT,
    TOTAL,
    PAYMENT_METHOD,
    OTHER
}