package com.example.authDemo.service

import com.example.authDemo.model.request.LoginRequest
import com.example.authDemo.model.request.RegisterRequest
import com.example.authDemo.model.response.AuthResponse
import com.example.authDemo.model.entity.User
import com.example.authDemo.repository.UserRepository
import com.example.authDemo.utility.JwtUtil
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val jwtUtil: JwtUtil,
    private val authenticationManager: AuthenticationManager
) {

    fun register(request: RegisterRequest): AuthResponse {
        if (userRepository.existsByEmail(request.email)) {
            throw IllegalArgumentException("Email already exists")
        }

        val user = User(
            email = request.email,
            password = passwordEncoder.encode(request.password),
            firstName = request.firstName,
            lastName = request.lastName
        )

        val savedUser = userRepository.save(user)
        val token = jwtUtil.generateToken(savedUser.email)

        return AuthResponse(
            token = token,
            email = savedUser.email,
            firstName = savedUser.firstName,
            lastName = savedUser.lastName
        )
    }

    fun login(request: LoginRequest): AuthResponse {
        authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(request.email, request.password)
        )

        val user = userRepository.findByEmail(request.email)
            .orElseThrow { IllegalArgumentException("Invalid credentials") }

        val token = jwtUtil.generateToken(user.email)

        return AuthResponse(
            token = token,
            email = user.email,
            firstName = user.firstName,
            lastName = user.lastName
        )
    }
}