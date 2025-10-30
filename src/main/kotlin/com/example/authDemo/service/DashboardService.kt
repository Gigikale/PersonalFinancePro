package com.example.authDemo.service

import com.example.authDemo.model.entity.User
import com.example.authDemo.model.response.DashboardResponse
import com.example.authDemo.model.response.ExpenseResponse
import com.example.authDemo.model.response.MonthlySummary
import com.example.authDemo.repository.BudgetTargetRepository
import com.example.authDemo.repository.ExpenseRepository
import com.example.authDemo.repository.UserRepository
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import java.time.YearMonth

@Service
class DashboardService(
    private val userRepository: UserRepository,
    private val expenseRepository: ExpenseRepository,
    private val budgetTargetRepository: BudgetTargetRepository,
    private val budgetService: BudgetService
) {

    fun getDashboard(month: YearMonth): DashboardResponse {
        val user = getCurrentUser()

        // Get current month expenses
        val currentMonthExpenses = expenseRepository.findByUserAndYearAndMonth(user, month.year, month.monthValue)
        val totalSpent = currentMonthExpenses.sumOf { it.amount }

        // Get budget targets for the month
        val budgetTargets = budgetTargetRepository.findByUserAndMonth(user, month)
        val totalBudget = budgetTargets.sumOf { it.monthlyTarget }

        // Get budget health
        val budgetHealth = budgetService.getBudgetHealth(month)

        // Get recent expenses (last 5)
        val recentExpenses = expenseRepository.findTop5ByUserOrderByDateDesc(user)
            .map { expense ->
                ExpenseResponse(
                    id = expense.id!!,
                    amount = expense.amount,
                    category = expense.category,
                    date = expense.date,
                    description = expense.description
                )
            }

        // Get spending by category
        val spendingByCategory = currentMonthExpenses
            .groupBy { it.category }
            .mapValues { (_, expenses) -> expenses.sumOf { it.amount } }

        val monthlySummary = MonthlySummary(
            totalSpent = totalSpent,
            totalBudget = totalBudget,
            month = month,
            savings = totalBudget - totalSpent
        )

        return DashboardResponse(
            monthlySummary = monthlySummary,
            budgetHealth = budgetHealth,
            recentExpenses = recentExpenses,
            spendingByCategory = spendingByCategory
        )
    }

    private fun getCurrentUser(): User {
        val email = SecurityContextHolder.getContext().authentication.name
        return userRepository.findByEmail(email)
            .orElseThrow { IllegalStateException("User not found") }
    }
}