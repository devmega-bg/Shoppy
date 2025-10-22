package com.mendhie.shoppy.domain.models


data class CategoryResponse(
    val code: Int,
    val message: String,
    val categories: List<Category>
)
