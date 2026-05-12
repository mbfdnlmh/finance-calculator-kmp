package com.example.financecalculator.domain

enum class CapitalizationType(val periodsPerYear: Int) {
    MONTHLY(12),
    QUARTERLY(4),
    YEARLY(1)
}