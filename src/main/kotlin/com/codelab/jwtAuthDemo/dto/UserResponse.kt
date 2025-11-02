package com.codelab.jwtAuthDemo.dto

import com.codelab.jwtAuthDemo.entity.TblUser

data class UserResponse(
    val id: Long?,
    val name: String?,
    val email: String?,
) {
    companion object {
        fun from(user: TblUser): UserResponse {
            return UserResponse(
                id = user.id,
                name = user.name,
                email = user.email
            )
        }
    }
}