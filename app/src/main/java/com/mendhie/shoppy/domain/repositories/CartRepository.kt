package com.mendhie.shoppy.domain.repositories

import com.mendhie.shoppy.data.database.ShoppyDao
import com.mendhie.shoppy.domain.models.Cart
import com.mendhie.shoppy.domain.models.Product
import kotlinx.coroutines.CoroutineScope
import javax.inject.Inject

class CartRepository @Inject constructor(private val dao: ShoppyDao, val scope: CoroutineScope) {

    suspend fun addProductToCart(product: Product) {
        val item = Cart(
            productId = product.id
        )
        dao.addToCart(item)
    }

    suspend fun removeProductFromCart(productId: String) {
        dao.removeFromCart(productId)
    }

    suspend fun getCartItems() = dao.getAllCartItems()

    suspend fun incrementQuantity(id: String) = dao.incrementQuantity(id)

    suspend fun decrementQuantity(id: String) = dao.decrementQuantity(id)

    suspend fun getProductById(productId: String): Product{
        return dao.getProductById(productId)
    }
}