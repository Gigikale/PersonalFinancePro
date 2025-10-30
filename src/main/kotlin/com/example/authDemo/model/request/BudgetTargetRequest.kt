package com.example.authDemo.model.request

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.time.YearMonth

data class SetBudgetTargetRequest(
    @field:NotBlank(message = "Category is required")
    val category: String,

    @field:NotNull
    @field:Positive(message = "Monthly target must be positive")
    val monthlyTarget: Double,

    @field:NotNull(message = "Month is required")
    val month: YearMonth
)

data class UpdateBudgetTargetRequest(
    @field:Positive(message = "Monthly target must be positive")
    val monthlyTarget: Double
)