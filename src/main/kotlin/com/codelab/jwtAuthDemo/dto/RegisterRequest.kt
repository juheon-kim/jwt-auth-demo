package com.codelab.jwtAuthDemo.dto



data class RegisterRequest(
    val email: String? = null,
    val password: String? = null,
    val name: String? = null
)
