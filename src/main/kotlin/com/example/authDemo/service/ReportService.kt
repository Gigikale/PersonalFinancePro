package com.example.authDemo.service

import com.example.authDemo.model.response.CategorySummaryResponse
import com.example.authDemo.model.response.MonthlyTrendResponse

interface ReportService {
    fun getCategorySummary(): List<CategorySummaryResponse>
    fun getMonthlyTrends(): List<MonthlyTrendResponse>
}