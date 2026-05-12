package com.example.financecalculator.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.financecalculator.domain.CapitalizationType
import kotlin.math.roundToInt

// Функция форматирования для KMP
private fun Double.formatCurrency(): String {
    val rounded = (this * 100.0).roundToInt() / 100.0
    return "$rounded ₽"
}

@Composable
fun CalculatorScreen(
    state: CalculatorUiState,
    onInitialAmountChange: (String) -> Unit,
    onAnnualRateChange: (String) -> Unit,
    onYearsChange: (String) -> Unit,
    onCapitalizationTypeChange: (CapitalizationType) -> Unit,
    onCalculateClick: () -> Unit,
    onClearClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Финансовый калькулятор",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        // Поля ввода
        OutlinedTextField(
            value = state.initialAmount,
            onValueChange = onInitialAmountChange,
            label = { Text("Начальная сумма") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = state.annualRate,
            onValueChange = onAnnualRateChange,
            label = { Text("Годовая ставка (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = state.years,
            onValueChange = onYearsChange,
            label = { Text("Срок (лет)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // Тип капитализации
        Text("Капитализация:", style = MaterialTheme.typography.labelLarge)

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            CapitalizationType.entries.forEach { type ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    RadioButton(
                        selected = state.capitalizationType == type,
                        onClick = { onCapitalizationTypeChange(type) }
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = when (type) {
                            CapitalizationType.MONTHLY -> "Ежемесячно"
                            CapitalizationType.QUARTERLY -> "Ежеквартально"
                            CapitalizationType.YEARLY -> "Ежегодно"
                        }
                    )
                }
            }
        }

        // Кнопки
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = onCalculateClick,
                modifier = Modifier.weight(1f)
            ) {
                Text("Рассчитать")
            }

            OutlinedButton(
                onClick = onClearClick,
                modifier = Modifier.weight(1f)
            ) {
                Text("Очистить")
            }
        }

        // Ошибка
        state.errorMessage?.let { error ->
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        // Результаты
        if (state.finalAmount != null && state.profit != null) {
            HorizontalDivider()

            Text(
                text = "Результат",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            ResultCard(
                label = "Конечная сумма",
                value = state.finalAmount.formatCurrency()
            )

            ResultCard(
                label = "Прибыль",
                value = state.profit.formatCurrency(),
                isProfit = true
            )

            // Простой график (текстовый вывод точек)
            if (state.chartData.isNotEmpty()) {
                Text(
                    text = "Рост капитала:",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Card {
                    Column(modifier = Modifier.padding(16.dp)) {
                        state.chartData.forEach { (year, amount) ->
                            Text(
                                text = "Год $year: ${amount.formatCurrency()}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ResultCard(
    label: String,
    value: String,
    isProfit: Boolean = false
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (isProfit)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium
            )
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}