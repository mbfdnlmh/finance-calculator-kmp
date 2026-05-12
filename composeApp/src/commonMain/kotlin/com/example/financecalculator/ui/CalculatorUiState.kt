package com.example.financecalculator.ui

import com.example.financecalculator.domain.CapitalizationType

data class CalculatorUiState(
    // Поля ввода
    val initialAmount: String = "",
    val annualRate: String = "",
    val years: String = "",
    val capitalizationType: CapitalizationType = CapitalizationType.MONTHLY,

    // Результаты
    val finalAmount: Double? = null,
    val profit: Double? = null,
    val chartData: List<Pair<Int, Double>> = emptyList(),

    // Ошибки валидации
    val errorMessage: String? = null
)