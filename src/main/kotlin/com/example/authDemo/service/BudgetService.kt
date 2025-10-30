package com.example.authDemo.service

import com.example.authDemo.model.entity.BudgetTarget
import com.example.authDemo.model.entity.User
import com.example.authDemo.model.request.SetBudgetTargetRequest
import com.example.authDemo.model.request.UpdateBudgetTargetRequest
import com.example.authDemo.model.response.BudgetHealthResponse
import com.example.authDemo.model.response.BudgetTargetResponse
import com.example.authDemo.repository.BudgetTargetRepository
import com.example.authDemo.repository.ExpenseRepository
import com.example.authDemo.repository.UserRepository
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import java.time.YearMonth

@Service
class BudgetService(
    private val budgetTargetRepository: BudgetTargetRepository,
    private val expenseRepository: ExpenseRepository,
    private val userRepository: UserRepository
) {

    fun setMonthlyTarget(request: SetBudgetTargetRequest): BudgetTargetResponse {
        val user = getCurrentUser()

        if (budgetTargetRepository.existsByUserAndCategoryAndMonth(user, request.category, request.month)) {
            throw IllegalArgumentException("Budget target for this category and month already exists")
        }

        val budgetTarget = BudgetTarget(
            category = request.category,
            monthlyTarget = request.monthlyTarget,
            month = request.month,
            user = user
        )
        val savedTarget = budgetTargetRepository.save(budgetTarget)
        return convertToResponse(savedTarget)
    }

    fun getBudgetTargets(month: YearMonth?): List<BudgetTargetResponse> {
        val user = getCurrentUser()
        val targets = if (month != null) {
            budgetTargetRepository.findByUserAndMonth(user, month)
        } else {
            budgetTargetRepository.findByUser(user)
        }
        return targets.map { convertToResponse(it) }
    }

    fun updateBudgetTarget(id: Long, request: UpdateBudgetTargetRequest): BudgetTargetResponse {
        val user = getCurrentUser()
        val budgetTarget = budgetTargetRepository.findByIdAndUser(id, user)
            .orElseThrow { IllegalArgumentException("Budget target not found or access denied") }

        val updatedTarget = budgetTarget.copy(
            monthlyTarget = request.monthlyTarget,
            updatedAt = java.time.LocalDateTime.now()
        )

        val savedTarget = budgetTargetRepository.save(updatedTarget)
        return convertToResponse(savedTarget)
    }

    fun deleteBudgetTarget(id: Long) {
        val user = getCurrentUser()
        val budgetTarget = budgetTargetRepository.findByIdAndUser(id, user)
            .orElseThrow { IllegalArgumentException("Budget target not found or access denied") }

        budgetTargetRepository.delete(budgetTarget)
    }

    fun getBudgetHealth(month: YearMonth): List<BudgetHealthResponse> {
        val user = getCurrentUser()
        val budgetTargets = budgetTargetRepository.findByUserAndMonth(user, month)
        val expenses = expenseRepository.findByUserAndYearAndMonth(user, month.year, month.monthValue)

        val categoryExpenses = expenses.groupBy { it.category }
            .mapValues { (_, expenses) -> expenses.sumOf { it.amount } }

        return budgetTargets.map { target ->
            val spent = categoryExpenses[target.category] ?: 0.0
            val status = if (spent <= target.monthlyTarget) "Under Target" else "Limit Exceeded"
            BudgetHealthResponse(
                category = target.category,
                spent = spent,
                target = target.monthlyTarget,
                status = status
            )
        }
    }

    private fun getCurrentUser(): User {
        val email = SecurityContextHolder.getContext().authentication.name
        return userRepository.findByEmail(email)
            .orElseThrow { IllegalStateException("User not found") }
    }

    private fun convertToResponse(budgetTarget: BudgetTarget): BudgetTargetResponse {
        return BudgetTargetResponse(
            id = budgetTarget.id!!,
            category = budgetTarget.category,
            monthlyTarget = budgetTarget.monthlyTarget,
            month = budgetTarget.month
        )
    }
}