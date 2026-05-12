package com.example.financecalculator.domain

import kotlin.math.pow

object FinanceCalculator {

    /**
     * Расчёт сложного процента.
     * Формула: A = P * (1 + r/n)^(n*t)
     * где:
     * P = начальная сумма
     * r = годовая ставка (десятичная, например 0.05 для 5%)
     * n = число капитализаций в год
     * t = количество лет
     */
    fun calculateFinalAmount(
        initialAmount: Double,
        annualRate: Double,
        years: Int,
        capitalizationType: CapitalizationType
    ): Double {
        require(initialAmount >= 0) { "Начальная сумма не может быть отрицательной" }
        require(annualRate >= 0) { "Ставка не может быть отрицательной" }
        require(years >= 0) { "Срок не может быть отрицательным" }

        val n = capitalizationType.periodsPerYear.toDouble()
        val r = annualRate / 100.0 // конвертируем проценты в десятичное

        return initialAmount * (1 + r / n).pow(n * years)
    }

    /**
     * Генерация точек графика (год, сумма) для визуализации.
     */
    fun generateChartData(
        initialAmount: Double,
        annualRate: Double,
        years: Int,
        capitalizationType: CapitalizationType
    ): List<Pair<Int, Double>> {
        return (0..years).map { year ->
            val amount = calculateFinalAmount(initialAmount, annualRate, year, capitalizationType)
            year to amount
        }
    }
}