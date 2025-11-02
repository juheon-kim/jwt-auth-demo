package com.codelab.jwtAuthDemo.service


import com.codelab.jwtAuthDemo.dto.RegisterRequest
import com.codelab.jwtAuthDemo.dto.UserResponse
import com.codelab.jwtAuthDemo.entity.TblUser
import com.codelab.jwtAuthDemo.repository.TblUserRepository
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class UserService(
    private val tblUserRepository: TblUserRepository,
    private val passwordEncoder: PasswordEncoder
) {

    fun createUser(request: RegisterRequest): UserResponse {
        val user = TblUser(
            name = request.name,
            email = request.email,
            password = passwordEncoder.encode(request.password),
        )
        val saveUser = tblUserRepository.save(user)
        return UserResponse.from(saveUser)
    }

    @Transactional(readOnly = true)
    open fun getUserByUsername(name: String): UserResponse {
        val user = tblUserRepository.findByName(name)
            .orElseThrow{
                UsernameNotFoundException("User not found")
            }
        return UserResponse.from(user)
    }
} 