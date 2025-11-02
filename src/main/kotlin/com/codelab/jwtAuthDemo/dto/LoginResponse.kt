package com.codelab.jwtAuthDemo.dto

import com.codelab.jwtAuthDemo.entity.TblUser

data class LoginResponse(
    val token: String,
    val user: UserResponse,
)