package com.example.authDemo.model.entity

import jakarta.persistence.*
import java.time.YearMonth
import java.time.LocalDateTime

@Entity
@Table(
    name = "budget_targets",
    uniqueConstraints = [UniqueConstraint(columnNames = ["user_id", "category", "month"])]
)
data class BudgetTarget(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    val category: String,

    @Column(nullable = false, name = "monthly_target")
    val monthlyTarget: Double,

    @Column(nullable = false)
    val month: YearMonth,

    @Column(name = "created_at")
    val createdAt: LocalDateTime = LocalDateTime.now(),

    @Column(name = "updated_at")
    val updatedAt: LocalDateTime = LocalDateTime.now(),

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    val user: User
)