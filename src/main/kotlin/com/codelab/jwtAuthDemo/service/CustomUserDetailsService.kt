package com.codelab.jwtAuthDemo.service

import com.codelab.jwtAuthDemo.repository.TblUserRepository
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service

@Service
class CustomUserDetailsService(
    private val tbUserRepository: TblUserRepository
) : UserDetailsService {
    
    override fun loadUserByUsername(name: String): UserDetails {
        val user = tbUserRepository.findByName(name)
            .orElseThrow { UsernameNotFoundException("사용자를 찾을 수 없습니다: $name") }

        return org.springframework.security.core.userdetails.User
            .withUsername(user.email)
            .password(user.password)
            .roles(user.role)
            .build()
    }
} 