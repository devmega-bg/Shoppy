package com.mendhie.shoppy.domain.models

data class UserResponse(
    val code: Int,
    val message: String,
    val user: User?
)
