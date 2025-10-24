package com.mendhie.domain.models

data class UserResponse(
    val code: Int,
    val message: String,
    val user: User?
)
