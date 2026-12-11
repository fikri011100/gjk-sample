package com.example.gojeksamplle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.gojeksamplle.transaction.presentation.config.GoCarConfig
import com.example.gojeksamplle.transaction.presentation.config.GoRideConfig
import com.example.gojeksamplle.transaction.presentation.screen.ServicePickerScreen
import com.example.gojeksamplle.transaction.presentation.screen.TransactionSummaryScreen
import com.example.gojeksamplle.ui.theme.GojekSamplleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GojekSamplleTheme(darkTheme = false, dynamicColor = false) {
                var selectedService by remember { mutableStateOf<String?>(null) }
                when (selectedService) {
                    "ride" -> TransactionSummaryScreen(
                        transaction = GoRideConfig.createTransaction(),
                        config = GoRideConfig.uiConfig,
                        onBack = { selectedService = null }
                    )
                    "car" -> TransactionSummaryScreen(
                        transaction = GoCarConfig.createTransaction(),
                        config = GoCarConfig.uiConfig,
                        onBack = { selectedService = null }
                    )
                    else -> ServicePickerScreen(
                        onGoRideClick = { selectedService = "ride" },
                        onGoCarClick = { selectedService = "car" }
                    )
                }
            }
        }
    }
}
