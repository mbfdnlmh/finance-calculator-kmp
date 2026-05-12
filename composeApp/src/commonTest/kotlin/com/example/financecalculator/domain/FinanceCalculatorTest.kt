package com.example.financecalculator.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class FinanceCalculatorTest {

    @Test
    fun calculateFinalAmount_yearlyCapitalization_correctResult() {
        val result = FinanceCalculator.calculateFinalAmount(
            initialAmount = 100000.0,
            annualRate = 10.0,
            years = 5,
            capitalizationType = CapitalizationType.YEARLY
        )

        // 100000 * (1 + 0.1)^5 = 161051
        assertEquals(161051.0, result, 1.0)
    }

    @Test
    fun calculateFinalAmount_monthlyCapitalization_higherThanYearly() {
        val yearly = FinanceCalculator.calculateFinalAmount(
            initialAmount = 100000.0,
            annualRate = 10.0,
            years = 5,
            capitalizationType = CapitalizationType.YEARLY
        )

        val monthly = FinanceCalculator.calculateFinalAmount(
            initialAmount = 100000.0,
            annualRate = 10.0,
            years = 5,
            capitalizationType = CapitalizationType.MONTHLY
        )

        assertTrue(monthly > yearly, "Месячная капитализация должна давать больше")
    }

    @Test
    fun calculateFinalAmount_zeroRate_returnsInitialAmount() {
        val result = FinanceCalculator.calculateFinalAmount(
            initialAmount = 50000.0,
            annualRate = 0.0,
            years = 10,
            capitalizationType = CapitalizationType.MONTHLY
        )

        assertEquals(50000.0, result, 0.01)
    }

    @Test
    fun calculateFinalAmount_zeroYears_returnsInitialAmount() {
        val result = FinanceCalculator.calculateFinalAmount(
            initialAmount = 75000.0,
            annualRate = 5.0,
            years = 0,
            capitalizationType = CapitalizationType.QUARTERLY
        )

        assertEquals(75000.0, result, 0.01)
    }

    @Test
    fun calculateFinalAmount_negativeAmount_throwsException() {
        assertFailsWith<IllegalArgumentException> {
            FinanceCalculator.calculateFinalAmount(
                initialAmount = -1000.0,
                annualRate = 5.0,
                years = 5,
                capitalizationType = CapitalizationType.YEARLY
            )
        }
    }

    @Test
    fun calculateFinalAmount_negativeRate_throwsException() {
        assertFailsWith<IllegalArgumentException> {
            FinanceCalculator.calculateFinalAmount(
                initialAmount = 10000.0,
                annualRate = -5.0,
                years = 5,
                capitalizationType = CapitalizationType.YEARLY
            )
        }
    }

    @Test
    fun generateChartData_correctNumberOfPoints() {
        val data = FinanceCalculator.generateChartData(
            initialAmount = 50000.0,
            annualRate = 8.0,
            years = 10,
            capitalizationType = CapitalizationType.MONTHLY
        )

        assertEquals(11, data.size) // 0..10 лет = 11 точек
    }

    @Test
    fun generateChartData_firstPointIsInitialAmount() {
        val data = FinanceCalculator.generateChartData(
            initialAmount = 30000.0,
            annualRate = 7.0,
            years = 5,
            capitalizationType = CapitalizationType.YEARLY
        )

        assertEquals(0, data.first().first)
        assertEquals(30000.0, data.first().second, 0.01)
    }

    @Test
    fun generateChartData_amountsAreIncreasing() {
        val data = FinanceCalculator.generateChartData(
            initialAmount = 10000.0,
            annualRate = 5.0,
            years = 5,
            capitalizationType = CapitalizationType.QUARTERLY
        )

        var prev = 0.0
        data.forEach { (_, amount) ->
            assertTrue(amount >= prev)
            prev = amount
        }
    }
}