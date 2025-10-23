package com.mendhie.shoppy.domain.repositories

import com.mendhie.shoppy.domain.models.CartProduct
import com.mendhie.shoppy.domain.models.Product

interface CartRepository {

    suspend fun addProductToCart(product: Product)

    suspend fun removeProductFromCart(productId: String)

    suspend fun getCartItems(): List<CartProduct>

    suspend fun incrementQuantity(id: String)

    suspend fun decrementQuantity(id: String)

    suspend fun getProductById(productId: String): Product
}