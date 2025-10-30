package com.example.authDemo.utility

object Constants {
    // Expense categories
    const val CATEGORY_FOOD = "Food"
    const val CATEGORY_TRANSPORT = "Transport"
    const val CATEGORY_ENTERTAINMENT = "Entertainment"
    const val CATEGORY_BILLS = "Bills"
    const val CATEGORY_SHOPPING = "Shopping"
    const val CATEGORY_HEALTHCARE = "Healthcare"
    const val CATEGORY_OTHER = "Other"

    val ALL_CATEGORIES = listOf(
        CATEGORY_FOOD,
        CATEGORY_TRANSPORT,
        CATEGORY_ENTERTAINMENT,
        CATEGORY_BILLS,
        CATEGORY_SHOPPING,
        CATEGORY_HEALTHCARE,
        CATEGORY_OTHER
    )

    // Budget status
    const val STATUS_UNDER_TARGET = "Under Target"
    const val STATUS_LIMIT_EXCEEDED = "Limit Exceeded"

    // Date formats
    const val DATE_FORMAT = "yyyy-MM-dd"
    const val MONTH_FORMAT = "yyyy-MM"
}