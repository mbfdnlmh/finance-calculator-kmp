package com.example.financecalculator.domain

import com.example.financecalculator.ui.CalculatorViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

@OptIn(ExperimentalCoroutinesApi::class)
class CalculatorViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: CalculatorViewModel

    @BeforeTest
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = CalculatorViewModel()
    }

    @AfterTest
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun onInitialAmountChange_updatesState() {
        viewModel.onInitialAmountChange("50000")
        assertEquals("50000", viewModel.state.value.initialAmount)
    }

    @Test
    fun onAnnualRateChange_updatesState() {
        viewModel.onAnnualRateChange("7.5")
        assertEquals("7.5", viewModel.state.value.annualRate)
    }

    @Test
    fun onYearsChange_updatesState() {
        viewModel.onYearsChange("10")
        assertEquals("10", viewModel.state.value.years)
    }

    @Test
    fun onCapitalizationTypeChange_updatesState() {
        viewModel.onCapitalizationTypeChange(CapitalizationType.QUARTERLY)
        assertEquals(CapitalizationType.QUARTERLY, viewModel.state.value.capitalizationType)
    }

    @Test
    fun onCalculateClick_validInput_calculatesResult() {
        viewModel.onInitialAmountChange("100000")
        viewModel.onAnnualRateChange("10")
        viewModel.onYearsChange("5")
        viewModel.onCalculateClick()

        assertNotNull(viewModel.state.value.finalAmount)
        assertNotNull(viewModel.state.value.profit)
        assertNull(viewModel.state.value.errorMessage)
    }

    @Test
    fun onCalculateClick_emptyAmount_showsError() {
        viewModel.onInitialAmountChange("")
        viewModel.onAnnualRateChange("10")
        viewModel.onYearsChange("5")
        viewModel.onCalculateClick()

        assertNotNull(viewModel.state.value.errorMessage)
        assertNull(viewModel.state.value.finalAmount)
    }

    @Test
    fun onCalculateClick_invalidRate_showsError() {
        viewModel.onInitialAmountChange("100000")
        viewModel.onAnnualRateChange("abc")
        viewModel.onYearsChange("5")
        viewModel.onCalculateClick()

        assertNotNull(viewModel.state.value.errorMessage)
    }

    @Test
    fun onCalculateClick_negativeYears_showsError() {
        viewModel.onInitialAmountChange("50000")
        viewModel.onAnnualRateChange("5")
        viewModel.onYearsChange("-1")
        viewModel.onCalculateClick()

        assertNotNull(viewModel.state.value.errorMessage)
    }

    @Test
    fun onClearClick_resetsState() {
        viewModel.onInitialAmountChange("100000")
        viewModel.onAnnualRateChange("10")
        viewModel.onYearsChange("5")
        viewModel.onCalculateClick()

        viewModel.onClearClick()

        assertEquals("", viewModel.state.value.initialAmount)
        assertEquals("", viewModel.state.value.annualRate)
        assertEquals("", viewModel.state.value.years)
        assertNull(viewModel.state.value.finalAmount)
        assertNull(viewModel.state.value.profit)
    }

    @Test
    fun onInputChange_clearsError() {
        viewModel.onCalculateClick() // создаст ошибку

        viewModel.onInitialAmountChange("50000")

        assertNull(viewModel.state.value.errorMessage)
    }
}