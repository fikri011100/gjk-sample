package com.example.gojeksamplle.transaction.presentation.config

import com.example.gojeksamplle.transaction.domain.model.Driver
import com.example.gojeksamplle.transaction.domain.model.PaymentDetail
import com.example.gojeksamplle.transaction.domain.model.PaymentType
import com.example.gojeksamplle.transaction.domain.model.TripDetail
import com.example.gojeksamplle.transaction.domain.model.Transaction

object GoCarConfig {
    val uiConfig = TransactionUiConfig(
        pageTitle = "Rangkuman transaksi",
        sections = listOf(
            SectionConfig(id = "header", order = 1, title = "GoCar", backgroundColor = 0xFF00C853, showDivider = false, padding = 24),
            SectionConfig(id = "promo", visible = false, order = 2, title = "Promo", backgroundColor = 0xFFFFF3E0, showDivider = true, padding = 16),
            SectionConfig(id = "driver", order = 2, title = "Driver", backgroundColor = 0xFFFFFFFF, showDivider = true, padding = 16),
            SectionConfig(id = "trip_detail", order = 3, title = "Trip Detail", backgroundColor = 0xFFFFFFFF, showDivider = true, padding = 16),
            SectionConfig(id = "payment_detail", order = 4, title = "Payment Detail", backgroundColor = 0xFFFFFFFF, showDivider = true, padding = 16),
            SectionConfig(id = "additional_action", order = 5, title = "Additional", backgroundColor = 0xFFFFFFFF, showDivider = true, padding = 16)
        ),
        theme = TransactionTheme(
            primaryColor = 0xFF388E3C,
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
            id = "RB-4877525-1255",
            serviceName = "gocar",
            serviceLabel = "MURAAH",
            serviceLogo = "https://example.com/go-car-logo.png",
            transactionDate = "30 Nov",
            transactionTime = "07:11",
            status = "Sudah sampai tujuan",
            driver = Driver(
                name = "Agus Rahmat",
                photoUrl = null,
                vehicle = "Toyota Avanza",
                plateNumber = "B 4049 SFX",
                phoneNumber = "+6281234567890"
            ),
            trip = TripDetail(
                pickup = "Warbes Putra Kembar",
                destination = "Synnex Metrodata Indonesia Logistic Center",
                distanceKm = 37.0
            ),
            payments = listOf(
                PaymentDetail(label = "Biaya Perjalanan", amount = 130400, type = PaymentType.FARE),
                PaymentDetail(label = "Biaya jasa aplikasi", amount = 14500, type = PaymentType.SERVICE_FEE),
                PaymentDetail(label = "Ongkos tol", amount = 9500, type = PaymentType.TOLL),
                PaymentDetail(label = "Diskon Voucher", amount = -15000, type = PaymentType.DISCOUNT),
                PaymentDetail(label = "Total", amount = 139400, type = PaymentType.TOTAL),
                PaymentDetail(label = "Bayar pakai PayLater", amount = 139236, type = PaymentType.PAYMENT_METHOD),
                PaymentDetail(label = "Bayar pakai GoPay Coins", amount = 164, type = PaymentType.OTHER)
            ),
            ratingEnabled = false
        )
    }
}
