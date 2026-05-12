package com.example.financecalculator.ui

import androidx.lifecycle.ViewModel
import com.example.financecalculator.domain.CapitalizationType
import com.example.financecalculator.domain.FinanceCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CalculatorViewModel : ViewModel() {

    private val _state = MutableStateFlow(CalculatorUiState())
    val state: StateFlow<CalculatorUiState> = _state.asStateFlow()

    fun onInitialAmountChange(value: String) {
        _state.update { it.copy(initialAmount = value, errorMessage = null) }
    }

    fun onAnnualRateChange(value: String) {
        _state.update { it.copy(annualRate = value, errorMessage = null) }
    }

    fun onYearsChange(value: String) {
        _state.update { it.copy(years = value, errorMessage = null) }
    }

    fun onCapitalizationTypeChange(type: CapitalizationType) {
        _state.update { it.copy(capitalizationType = type, errorMessage = null) }
    }

    fun onCalculateClick() {
        val currentState = _state.value

        // Валидация
        val initialAmount = currentState.initialAmount.toDoubleOrNull()
        val annualRate = currentState.annualRate.toDoubleOrNull()
        val years = currentState.years.toIntOrNull()

        when {
            initialAmount == null || initialAmount <= 0 -> {
                _state.update { it.copy(errorMessage = "Введите корректную начальную сумму") }
                return
            }
            annualRate == null || annualRate < 0 -> {
                _state.update { it.copy(errorMessage = "Введите корректную процентную ставку") }
                return
            }
            years == null || years <= 0 -> {
                _state.update { it.copy(errorMessage = "Введите корректный срок (в годах)") }
                return
            }
        }

        // Расчёт
        try {
            val finalAmount = FinanceCalculator.calculateFinalAmount(
                initialAmount = initialAmount,
                annualRate = annualRate,
                years = years,
                capitalizationType = currentState.capitalizationType
            )

            val profit = finalAmount - initialAmount

            val chartData = FinanceCalculator.generateChartData(
                initialAmount = initialAmount,
                annualRate = annualRate,
                years = years,
                capitalizationType = currentState.capitalizationType
            )

            _state.update {
                it.copy(
                    finalAmount = finalAmount,
                    profit = profit,
                    chartData = chartData,
                    errorMessage = null
                )
            }
        } catch (e: Exception) {
            _state.update { it.copy(errorMessage = "Ошибка расчёта: ${e.message}") }
        }
    }

    fun onClearClick() {
        _state.value = CalculatorUiState()
    }
}