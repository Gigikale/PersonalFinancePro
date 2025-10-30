package com.example.authDemo.controller

import com.example.authDemo.model.response.CategorySummaryResponse
import com.example.authDemo.model.response.MonthlyTrendResponse
import com.example.authDemo.service.ReportService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/reports")
@Tag(name = "Reports", description = "Financial reports endpoints")
@SecurityRequirement(name = "bearerAuth")
class ReportController(private val reportService: ReportService) {

    @GetMapping("/category-summary")
    @Operation(summary = "Get total spending by category (all-time view)")
    fun getCategorySummary(): List<CategorySummaryResponse> {
        return reportService.getCategorySummary()
    }

    @GetMapping("/monthly-trends")
    @Operation(summary = "Get monthly spending patterns over time")
    fun getMonthlyTrends(): List<MonthlyTrendResponse> {
        return reportService.getMonthlyTrends()
    }
}