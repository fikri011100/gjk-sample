package com.example.gojeksamplle.transaction.presentation.config

data class SectionConfig(
    val id: String,
    val visible: Boolean = true,
    val order: Int,
    val title: String? = null,
    val backgroundColor: Long? = null,
    val showDivider: Boolean = true,
    val padding: Int = 16
)