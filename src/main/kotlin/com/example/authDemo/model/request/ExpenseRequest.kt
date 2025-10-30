package com.example.authDemo.model.request

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.time.LocalDate

data class AddExpenseRequest(
    @field:NotNull
    @field:Positive(message = "Amount must be positive")
    val amount: Double,

    @field:NotBlank(message = "Category is required")
    val category: String,

    val date: LocalDate = LocalDate.now(),

    val description: String? = null
)

data class UpdateExpenseRequest(
    @field:Positive(message = "Amount must be positive")
    val amount: Double? = null,
    val category: String? = null,
    val date: LocalDate? = null,
    val description: String? = null
)