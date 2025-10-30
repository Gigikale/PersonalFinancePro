package com.example.authDemo.model.response

import java.time.YearMonth

data class BudgetTargetResponse(
    val id: Long,
    val category: String,
    val monthlyTarget: Double,
    val month: YearMonth
)