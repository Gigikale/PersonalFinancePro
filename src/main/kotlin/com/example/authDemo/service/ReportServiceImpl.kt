package com.example.authDemo.service

import com.example.authDemo.model.entity.User
import com.example.authDemo.model.response.CategorySummaryResponse
import com.example.authDemo.model.response.MonthlyTrendResponse
import com.example.authDemo.repository.ExpenseRepository
import com.example.authDemo.repository.UserRepository
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import java.time.YearMonth

@Service
class ReportServiceImpl(
    private val expenseRepository: ExpenseRepository,
    private val userRepository: UserRepository
) : ReportService {

    override fun getCategorySummary(): List<CategorySummaryResponse> {
        val user = getCurrentUser()
        val expenses = expenseRepository.findByUserOrderByDateDesc(user)

        val categorySummary = expenses.groupBy { it.category }
            .map { (category, expenses) ->
                CategorySummaryResponse(
                    category = category,
                    totalSpent = expenses.sumOf { it.amount },
                    transactionCount = expenses.size
                )
            }
            .sortedByDescending { it.totalSpent }

        return categorySummary
    }

    override fun getMonthlyTrends(): List<MonthlyTrendResponse> {
        val user = getCurrentUser()
        val expenses = expenseRepository.findByUserOrderByDateDesc(user)

        val monthlyTrends = expenses.groupBy {
            YearMonth.from(it.date)
        }.map { (yearMonth, monthlyExpenses) ->
            val categoryBreakdown = monthlyExpenses.groupBy { it.category }
                .mapValues { (_, categoryExpenses) ->
                    categoryExpenses.sumOf { it.amount }
                }

            MonthlyTrendResponse(
                month = yearMonth,
                totalSpent = monthlyExpenses.sumOf { it.amount },
                categoryBreakdown = categoryBreakdown
            )
        }.sortedByDescending { it.month }

        return monthlyTrends
    }

    private fun getCurrentUser(): User {
        val email = SecurityContextHolder.getContext().authentication.name
        return userRepository.findByEmail(email)
            .orElseThrow { IllegalStateException("User not found") }
    }
}