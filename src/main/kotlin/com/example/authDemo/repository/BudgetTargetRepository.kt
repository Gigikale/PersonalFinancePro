package com.example.authDemo.repository

import com.example.authDemo.model.entity.BudgetTarget
import com.example.authDemo.model.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import java.time.YearMonth
import java.util.*

interface BudgetTargetRepository : JpaRepository<BudgetTarget, Long> {

    fun findByUserAndCategoryAndMonth(user: User, category: String, month: YearMonth): BudgetTarget?

    fun findByUserAndMonth(user: User, month: YearMonth): List<BudgetTarget>

    fun existsByUserAndCategoryAndMonth(user: User, category: String, month: YearMonth): Boolean

    fun findByIdAndUser(id: Long, user: User): Optional<BudgetTarget>

    fun findByUser(user: User): List<BudgetTarget>
}