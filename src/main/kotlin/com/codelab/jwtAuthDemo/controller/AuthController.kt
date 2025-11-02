package com.codelab.jwtAuthDemo.controller

import com.codelab.jwtAuthDemo.config.AuthService
import com.codelab.jwtAuthDemo.dto.LoginRequest
import com.codelab.jwtAuthDemo.dto.RegisterRequest
import com.codelab.jwtAuthDemo.dto.UserResponse
import com.codelab.jwtAuthDemo.service.UserService
import com.codelab.jwtAuthDemo.util.ResData
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.parameters.RequestBody
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.servlet.function.EntityResponse


@Tag(name = "인증", description = "사용자 인증 관련 API")
@RestController
@RequestMapping(path = ["/api/auth"])
open class AuthController(
    private val authService: AuthService,
    private val userService: UserService,
) {
    @Operation(summary = "Register a new user")
    @ApiResponses(
        ApiResponse(
            responseCode = "200",
            description = "로그인 성공",
            content = [Content(schema = Schema(implementation = RegisterRequest::class))]
            ),
        ApiResponse(responseCode = "400", description = "잘못된 요청 데이터"),
        ApiResponse(responseCode = "401", description = "인증 실패")
    )
    @PostMapping(path = ["/register"])
    open fun register(
        @Valid @RequestBody request: RegisterRequest): ResponseEntity<*> =
        try {
            val userResponses =  userService.createUser(request)
            ResData.success(userResponses, "회원가입이 성공적으로 완료되었습니다.")
        } catch (e: Exception) {
            ResData.fail("회원가입실패: ${e.message}")
        }

    @Operation(summary = "로그인", description = "사용자명과 비밀번호로 로그인하여 JWT 토큰을 발급받습니다.")
    @ApiResponses(
        value = [
        ]
    )
    @PostMapping("/login")
    fun login(@Valid @RequestBody request: LoginRequest): ResponseEntity<*> =
        try {
            val loginResponse = authService.login(request)
            ResData.success(loginResponse, "로그인 성공")
        } catch (e: Exception) {
            ResData.fail("로그인 실패: ${e.message}")
        }
}