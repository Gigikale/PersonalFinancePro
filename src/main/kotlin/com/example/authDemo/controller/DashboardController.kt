package com.example.authDemo.controller

import com.example.authDemo.service.DashboardService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.format.annotation.DateTimeFormat
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.YearMonth

@RestController
@RequestMapping("/api/dashboard")
@Tag(name = "Dashboard", description = "Dashboard data endpoints")
@SecurityRequirement(name = "bearerAuth")
class DashboardController(private val dashboardService: DashboardService) {

    @GetMapping
    @Operation(summary = "Get dashboard data for a specific month")
    fun getDashboard(
        @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM") month: YearMonth?
    ) = dashboardService.getDashboard(month ?: YearMonth.now())
}