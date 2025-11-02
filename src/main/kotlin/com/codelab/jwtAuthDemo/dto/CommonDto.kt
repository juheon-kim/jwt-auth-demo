package com.codelab.jwtAuthDemo.dto

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDateTime

// API 공통 응답 DTO
data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T? = null,
    val timestamp: LocalDateTime = LocalDateTime.now()
) {
    companion object {
        fun <T> success(data: T? = null, message: String = "성공"): ApiResponse<T> {
            return ApiResponse(success = true, message = message, data = data)
        }
        
        fun <T> error(message: String, data: T? = null): ApiResponse<T> {
            return ApiResponse(success = false, message = message, data = data)
        }
    }
}

// 에러 응답 DTO
data class ErrorResponse(
    val error: String,
    val message: String,
    val path: String? = null,
    val timestamp: LocalDateTime = LocalDateTime.now(),
    val details: Map<String, Any>? = null
)

// 페이징 정보 DTO
data class PageInfo(
    @JsonProperty("current_page")
    val currentPage: Int,
    
    @JsonProperty("total_pages")
    val totalPages: Int,
    
    @JsonProperty("total_elements")
    val totalElements: Long,
    
    val size: Int,
    
    @JsonProperty("has_next")
    val hasNext: Boolean,
    
    @JsonProperty("has_previous")
    val hasPrevious: Boolean
)

// 검색 요청 DTO
data class SearchRequest(
    val keyword: String,
    val page: Int = 0,
    val size: Int = 20,
    
    @JsonProperty("sort_by")
    val sortBy: String = "createdAt",
    
    @JsonProperty("sort_direction")
    val sortDirection: String = "desc"
) 