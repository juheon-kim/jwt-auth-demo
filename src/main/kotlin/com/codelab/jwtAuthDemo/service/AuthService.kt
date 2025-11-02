package com.codelab.jwtAuthDemo.config


import com.codelab.jwtAuthDemo.dto.LoginRequest
import com.codelab.jwtAuthDemo.dto.LoginResponse
import com.codelab.jwtAuthDemo.service.CustomUserDetailsService
import com.codelab.jwtAuthDemo.service.UserService
import com.codelab.jwtAuthDemo.util.JwtUtil
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val authenticationManager: AuthenticationManager,
    private val userDetailsService: CustomUserDetailsService,
    private val userService: UserService,
    private val jwtUtil: JwtUtil
) {

    fun login(request: LoginRequest): LoginResponse? {
        try {
            authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken(request.name, request.password)
            )
        } catch (e: Exception) {
            throw Exception("사용자명 또는 비밀번호가 올바르지 않습니다")
        }

        val userDetails: UserDetails = userDetailsService.loadUserByUsername(request.name)
        val token = jwtUtil.generateToken(userDetails)
        val user = userService.getUserByUsername(request.name)

            return LoginResponse(
                token = token,
                user = user,
            )
        }
} 