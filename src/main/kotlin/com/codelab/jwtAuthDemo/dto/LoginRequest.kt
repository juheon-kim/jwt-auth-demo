package com.codelab.jwtAuthDemo.dto

data class LoginRequest(
    val name: String,
    val password: String
)