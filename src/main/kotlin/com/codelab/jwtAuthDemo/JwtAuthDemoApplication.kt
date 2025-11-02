package com.codelab.jwtAuthDemo

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class JwtAuthDemoApplication

fun main(args: Array<String>) {
    runApplication<JwtAuthDemoApplication>(*args)
} 