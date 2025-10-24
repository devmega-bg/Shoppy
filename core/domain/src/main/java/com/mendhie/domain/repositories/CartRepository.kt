package com.mendhie.domain.repositories

interface CartRepository {

    suspend fun addProductToCart(product: com.mendhie.domain.models.Product)

    suspend fun removeProductFromCart(productId: String)

    suspend fun getCartItems(): List<com.mendhie.domain.models.CartProduct>

    suspend fun incrementQuantity(id: String)

    suspend fun decrementQuantity(id: String)

    suspend fun getProductById(productId: String): com.mendhie.domain.models.Product
}