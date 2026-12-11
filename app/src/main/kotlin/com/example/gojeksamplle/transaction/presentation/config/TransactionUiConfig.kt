package com.example.gojeksamplle.transaction.presentation.config

data class TransactionUiConfig(
    val pageTitle: String = "Rangkuman transaksi",
    val sections: List<SectionConfig>,
    val theme: TransactionTheme,
    val bottomActions: List<ActionConfig>
)