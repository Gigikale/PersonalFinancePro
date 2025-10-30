package com.example.authDemo.model.response

data class BudgetHealthResponse(
    val category: String,
    val spent: Double,
    val target: Double,
    val status: String
)