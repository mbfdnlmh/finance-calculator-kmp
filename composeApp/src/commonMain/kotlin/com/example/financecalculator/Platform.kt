package com.example.financecalculator

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform