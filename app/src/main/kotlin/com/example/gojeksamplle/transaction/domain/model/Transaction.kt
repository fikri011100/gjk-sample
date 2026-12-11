package com.example.gojeksamplle.transaction.domain.model

data class Transaction(
    val id: String,
    val serviceName: String,
    val serviceLabel: String?,
    val serviceLogo: String?,
    val transactionDate: String,
    val transactionTime: String,
    val status: String,
    val driver: Driver?,
    val trip: TripDetail,
    val payments: List<PaymentDetail>,
    val ratingEnabled: Boolean = false
)