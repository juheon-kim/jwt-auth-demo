package com.codelab.jwtAuthDemo.dto

import lombok.Data

@Data
open class AuthRequest {
    private var email: String? = null
    private var password: String? = null
}