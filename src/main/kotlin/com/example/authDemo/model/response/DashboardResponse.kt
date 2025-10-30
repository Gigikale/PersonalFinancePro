package com.example.authDemo.model.response

data class DashboardResponse(
    val monthlySummary: MonthlySummary,
    val budgetHealth: List<BudgetHealthResponse>,
    val recentExpenses: List<ExpenseResponse>,
    val spendingByCategory: Map<String, Double>
)