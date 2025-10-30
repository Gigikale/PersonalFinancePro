package com.example.authDemo.service

import com.example.authDemo.model.entity.Expense
import com.example.authDemo.model.entity.User
import com.example.authDemo.model.request.AddExpenseRequest
import com.example.authDemo.model.request.UpdateExpenseRequest
import com.example.authDemo.model.response.ExpenseResponse
import com.example.authDemo.repository.ExpenseRepository
import com.example.authDemo.repository.UserRepository
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import java.time.LocalDate
import java.time.LocalDateTime

@Service
class ExpenseService(
    private val expenseRepository: ExpenseRepository,
    private val userRepository: UserRepository
) {

    fun addExpense(request: AddExpenseRequest): ExpenseResponse {
        val user = getCurrentUser()
        val expense = Expense(
            amount = request.amount,
            category = request.category,
            date = request.date,
            description = request.description,
            user = user
        )
        val savedExpense = expenseRepository.save(expense)
        return convertToResponse(savedExpense)
    }

    fun getUserExpenses(): List<ExpenseResponse> {
        val user = getCurrentUser()
        return expenseRepository.findByUserOrderByDateDesc(user).map { convertToResponse(it) }
    }

    fun getExpensesByCategory(category: String): List<ExpenseResponse> {
        val user = getCurrentUser()
        return expenseRepository.findByUserAndCategory(user, category).map { convertToResponse(it) }
    }

    fun getExpensesByDateRange(startDate: LocalDate, endDate: LocalDate): List<ExpenseResponse> {
        val user = getCurrentUser()
        return expenseRepository.findByUserAndDateBetween(user, startDate, endDate).map { convertToResponse(it) }
    }

    fun getExpensesByMonth(year: Int, month: Int): List<ExpenseResponse> {
        val user = getCurrentUser()
        return expenseRepository.findByUserAndYearAndMonth(user, year, month).map { convertToResponse(it) }
    }

    fun updateExpense(id: Long, request: UpdateExpenseRequest): ExpenseResponse {
        val user = getCurrentUser()
        val expense = expenseRepository.findByIdAndUser(id, user)
            .orElseThrow { IllegalArgumentException("Expense not found or access denied") }

        val updatedExpense = expense.copy(
            amount = request.amount ?: expense.amount,
            category = request.category ?: expense.category,
            date = request.date ?: expense.date,
            description = request.description ?: expense.description,
            updatedAt = LocalDateTime.now()
        )

        val savedExpense = expenseRepository.save(updatedExpense)
        return convertToResponse(savedExpense)
    }

    fun deleteExpense(id: Long) {
        val user = getCurrentUser()
        val expense = expenseRepository.findByIdAndUser(id, user)
            .orElseThrow { IllegalArgumentException("Expense not found or access denied") }

        expenseRepository.delete(expense)
    }

    private fun getCurrentUser(): User {
        val email = SecurityContextHolder.getContext().authentication.name
        return userRepository.findByEmail(email)
            .orElseThrow { IllegalStateException("User not found") }
    }

    private fun convertToResponse(expense: Expense): ExpenseResponse {
        return ExpenseResponse(
            id = expense.id!!,
            amount = expense.amount,
            category = expense.category,
            date = expense.date,
            description = expense.description
        )
    }
}