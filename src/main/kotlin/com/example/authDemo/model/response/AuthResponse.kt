package com.example.authDemo.model.response

data class AuthResponse(
    val token: String,
    val email: String,
    val firstName: String,
    val lastName: String
)
