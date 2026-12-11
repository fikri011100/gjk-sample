package com.example.gojeksamplle.transaction.presentation.config

import com.example.gojeksamplle.transaction.domain.model.Driver
import com.example.gojeksamplle.transaction.domain.model.PaymentDetail
import com.example.gojeksamplle.transaction.domain.model.PaymentType
import com.example.gojeksamplle.transaction.domain.model.TripDetail
import com.example.gojeksamplle.transaction.domain.model.Transaction

object GoRideConfig {
    val uiConfig = TransactionUiConfig(
        pageTitle = "Rangkuman Transaksi",
        sections = listOf(
            SectionConfig(id = "header", order = 1, title = "GoRide", backgroundColor = 0xFFFFFFFF, showDivider = false, padding = 24),
            SectionConfig(id = "promo", order = 2, title = "Promo", backgroundColor = 0xFFFFF3E0, showDivider = true, padding = 16),
            SectionConfig(id = "rating", order = 3, title = "Rating", backgroundColor = 0xFFFFF3E0, showDivider = true, padding = 16),
            SectionConfig(id = "driver", order = 4, title = "Driver", backgroundColor = 0xFFFFF3E0, showDivider = true, padding = 16),
            SectionConfig(id = "info_banner", order = 5, title = "", backgroundColor = 0xFFFFF3E0, showDivider = false, padding = 16),
            SectionConfig(id = "trip_detail", order = 6, title = "Trip Detail", backgroundColor = 0xFFFFF3E0, showDivider = true, padding = 16),
            SectionConfig(id = "payment_detail", order = 7, title = "Payment Detail", backgroundColor = 0xFFFFF3E0, showDivider = true, padding = 16)
        ),
        theme = TransactionTheme(
            primaryColor = 0xFF00AA13,
            backgroundColor = 0xFFFFFFFF,
            textColor = 0xFF212121,
            secondaryTextColor = 0xFF757575
        ),
        bottomActions = listOf(
            ActionConfig(id = "help", label = "Bantuan", style = ActionStyle.OUTLINED),
            ActionConfig(id = "download", label = "Download Bukti", style = ActionStyle.OUTLINED)
        )
    )

    fun createTransaction(): Transaction {
        return Transaction(
            id = "RB-3794796-54178978",
            serviceName = "goride",
            serviceLabel = "HEMAT",
            serviceLogo = "https://example.com/go-ride-logo.png",
            transactionDate = "Senin, 26 Jan",
            transactionTime = "17:52",
            status = "Sudah sampai tujuan",
            driver = Driver(
                name = "Agus Rahmat",
                photoUrl = "https://example.com/driver-photo.jpg",
                vehicle = "Honda Vario",
                plateNumber = "B 4049 SFX",
                phoneNumber = "+6281234567890"
            ),
            trip = TripDetail(
                pickup = "District 8",
                destination = "MONGSIM Bakery & Coffee",
                distanceKm = 3.3
            ),
            payments = listOf(
                PaymentDetail(label = "Bayar dengan GoPay Coins", amount = 66, type = PaymentType.OTHER),
                PaymentDetail(label = "Bayar dengan GoPay Later", amount = 9434, type = PaymentType.PAYMENT_METHOD)
            ),
            ratingEnabled = true
        )
    }
}
