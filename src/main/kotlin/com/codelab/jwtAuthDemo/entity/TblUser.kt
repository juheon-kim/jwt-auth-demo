package com.codelab.jwtAuthDemo.entity

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
@Table(name = "TBL_USER")
open class TblUser {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    open var id: Long? = null
    
    @Column(nullable = false, unique = true)
    open var email: String? = null
    
    @Column(nullable = false)
    open var password: String? = null
    
    @Column(nullable = false)
    open var name: String? = null
    
    @Column(nullable = false)
    open var role: String? = null
    
    @Column(name = "created_at")
    open var createdAt: LocalDateTime? = null
    
    constructor()
    
    constructor(
        email: String?,
        password: String?,
        name: String?,
        role: String?,
        createdAt: LocalDateTime? = LocalDateTime.now()
    ) {
        this.email = email
        this.password = password
        this.name = name
        this.role = role
        this.createdAt = createdAt
    }
}