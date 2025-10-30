package com.example.authDemo.controller

import com.example.authDemo.model.request.AddExpenseRequest
import com.example.authDemo.model.request.UpdateExpenseRequest
import com.example.authDemo.model.response.ExpenseResponse
import com.example.authDemo.service.ExpenseService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.LocalDate

@RestController
@RequestMapping("/api/expenses")
@Tag(name = "Expenses", description = "Expense management endpoints")
@SecurityRequirement(name = "bearerAuth")
class ExpenseController(private val expenseService: ExpenseService) {

    @PostMapping
    @Operation(summary = "Add a new expense")
    fun addExpense(@Valid @RequestBody request: AddExpenseRequest): ResponseEntity<ExpenseResponse> {
        val expense = expenseService.addExpense(request)
        return ResponseEntity(expense, HttpStatus.CREATED)
    }

    @GetMapping
    @Operation(summary = "Get expenses with optional filters")
    fun getExpenses(
        @RequestParam(required = false) category: String?,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) startDate: LocalDate?,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) endDate: LocalDate?,
        @RequestParam(required = false) month: String? // format: YYYY-MM
    ): List<ExpenseResponse> {
        return when {
            category != null && startDate != null && endDate != null -> {
                expenseService.getExpensesByDateRange(startDate, endDate)
                    .filter { it.category == category }
            }
            category != null -> expenseService.getExpensesByCategory(category)
            startDate != null && endDate != null -> expenseService.getExpensesByDateRange(startDate, endDate)
            month != null -> {
                val yearMonth = java.time.YearMonth.parse(month)
                expenseService.getExpensesByMonth(yearMonth.year, yearMonth.monthValue)
            }
            else -> expenseService.getUserExpenses()
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an existing expense")
    fun updateExpense(
        @PathVariable id: Long,
        @Valid @RequestBody request: UpdateExpenseRequest
    ): ResponseEntity<ExpenseResponse> {
        val expense = expenseService.updateExpense(id, request)
        return ResponseEntity.ok(expense)
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an expense")
    fun deleteExpense(@PathVariable id: Long): ResponseEntity<Void> {
        expenseService.deleteExpense(id)
        return ResponseEntity.noContent().build()
    }
}