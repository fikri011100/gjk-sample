package com.example.gojeksamplle.transaction.domain.model

data class TripDetail(
    val pickup: String,
    val destination: String,
    val distanceKm: Double?
)