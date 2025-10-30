package com.example.authDemo.model.response

data class CategorySummaryResponse(
    val category: String,
    val totalSpent: Double,
    val transactionCount: Int
)