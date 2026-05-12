package com.example.financecalculator

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.financecalculator.ui.CalculatorScreen
import com.example.financecalculator.ui.CalculatorViewModel

@Composable
fun App() {
    MaterialTheme {
        val viewModel: CalculatorViewModel = viewModel { CalculatorViewModel() }
        val state by viewModel.state.collectAsState()

        Surface(
            modifier = Modifier,
            color = MaterialTheme.colorScheme.background
        ) {
            CalculatorScreen(
                state = state,
                onInitialAmountChange = viewModel::onInitialAmountChange,
                onAnnualRateChange = viewModel::onAnnualRateChange,
                onYearsChange = viewModel::onYearsChange,
                onCapitalizationTypeChange = viewModel::onCapitalizationTypeChange,
                onCalculateClick = viewModel::onCalculateClick,
                onClearClick = viewModel::onClearClick
            )
        }
    }
}