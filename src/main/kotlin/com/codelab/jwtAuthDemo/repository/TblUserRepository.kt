package com.codelab.jwtAuthDemo.repository

import com.codelab.jwtAuthDemo.entity.TblUser
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface TblUserRepository : JpaRepository<TblUser, Long> {
    fun findByName(name: String): Optional<TblUser>
    fun findByEmail(email: String): TblUser
}