package com.example.authDemo.model.response

import java.time.YearMonth

data class MonthlySummary(
    val totalSpent: Double,
    val totalBudget: Double,
    val month: YearMonth,
    val savings: Double
)