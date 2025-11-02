package com.codelab.jwtAuthDemo.dto

import lombok.Data

@Data
open class AuthResponse {
    private var token: String? = null

    public fun findByToken(token: String): AuthResponse? {
        return AuthResponse();
    }
}