package com.example.authDemo.model.response

import java.time.LocalDate

data class ExpenseResponse(
    val id: Long,
    val amount: Double,
    val category: String,
    val date: LocalDate,
    val description: String?
)