package com.example.authDemo.model.response

import java.time.YearMonth

data class MonthlyTrendResponse(
    val month: YearMonth,
    val totalSpent: Double,
    val categoryBreakdown: Map<String, Double>
)