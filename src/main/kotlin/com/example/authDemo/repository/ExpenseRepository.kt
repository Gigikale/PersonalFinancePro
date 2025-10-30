package com.example.authDemo.repository

import com.example.authDemo.model.entity.Expense
import com.example.authDemo.model.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.time.LocalDate
import java.util.*

interface ExpenseRepository : JpaRepository<Expense, Long> {

    fun findByUserOrderByDateDesc(user: User): List<Expense>

    fun findByUserAndCategory(user: User, category: String): List<Expense>

    fun findByUserAndDateBetween(user: User, startDate: LocalDate, endDate: LocalDate): List<Expense>

    @Query("SELECT e FROM Expense e WHERE e.user = :user AND YEAR(e.date) = :year AND MONTH(e.date) = :month")
    fun findByUserAndYearAndMonth(
        @Param("user") user: User,
        @Param("year") year: Int,
        @Param("month") month: Int
    ): List<Expense>

    fun findTop5ByUserOrderByDateDesc(user: User): List<Expense>

    fun findByIdAndUser(id: Long, user: User): Optional<Expense>
}