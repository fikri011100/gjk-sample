package com.example.gojeksamplle.transaction.presentation.config

data class ActionConfig(
    val id: String,
    val label: String,
    val style: ActionStyle,
    val visible: Boolean = true,
    val enabled: Boolean = true
)

enum class ActionStyle {
    PRIMARY,
    OUTLINED,
    TEXT
}