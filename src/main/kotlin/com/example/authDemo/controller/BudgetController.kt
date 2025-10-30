package com.example.authDemo.controller

import com.example.authDemo.model.request.SetBudgetTargetRequest
import com.example.authDemo.model.request.UpdateBudgetTargetRequest
import com.example.authDemo.model.response.BudgetHealthResponse
import com.example.authDemo.model.response.BudgetTargetResponse
import com.example.authDemo.service.BudgetService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.YearMonth

@RestController
@RequestMapping("/api/budgets")
@Tag(name = "Budgets", description = "Budget management endpoints")
@SecurityRequirement(name = "bearerAuth")
class BudgetController(private val budgetService: BudgetService) {

    @PostMapping("/targets")
    @Operation(summary = "Set monthly budget target")
    fun setMonthlyTarget(@Valid @RequestBody request: SetBudgetTargetRequest): ResponseEntity<BudgetTargetResponse> {
        return try {
            val target = budgetService.setMonthlyTarget(request)
            ResponseEntity(target, HttpStatus.CREATED)
        } catch (e: IllegalArgumentException) {
            ResponseEntity(HttpStatus.CONFLICT)
        }
    }

    @GetMapping("/targets")
    @Operation(summary = "Get all budget targets for a user")
    fun getBudgetTargets(
        @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") month: YearMonth?
    ): List<BudgetTargetResponse> {
        return budgetService.getBudgetTargets(month)
    }

    @PutMapping("/targets/{id}")
    @Operation(summary = "Update a budget target")
    fun updateBudgetTarget(
        @PathVariable id: Long,
        @Valid @RequestBody request: UpdateBudgetTargetRequest
    ): ResponseEntity<BudgetTargetResponse> {
        val target = budgetService.updateBudgetTarget(id, request)
        return ResponseEntity.ok(target)
    }

    @DeleteMapping("/targets/{id}")
    @Operation(summary = "Delete a budget target")
    fun deleteBudgetTarget(@PathVariable id: Long): ResponseEntity<Void> {
        budgetService.deleteBudgetTarget(id)
        return ResponseEntity.noContent().build()
    }

    @GetMapping("/health")
    @Operation(summary = "Get budget health for a specific month")
    fun getBudgetHealth(
        @RequestParam @DateTimeFormat(pattern = "yyyy-MM") month: YearMonth
    ): List<BudgetHealthResponse> {
        return budgetService.getBudgetHealth(month)
    }
}