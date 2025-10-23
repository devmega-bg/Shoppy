package com.mendhie.shoppy.domain.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_table")
data class Cart(
    @PrimaryKey
    val productId: String,
    var quantity: Int = 1
)

data class CartProduct(
    @PrimaryKey
    val productId: String,
    var quantity: Int = 1,
    val title: String,
    val price: Double,
    val description: String,
    val image: String,
)