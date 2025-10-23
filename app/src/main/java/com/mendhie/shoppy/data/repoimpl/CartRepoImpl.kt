package com.mendhie.shoppy.data.repoimpl

import com.mendhie.shoppy.data.database.ShoppyDao
import com.mendhie.shoppy.domain.models.Cart
import com.mendhie.shoppy.domain.models.Product
import com.mendhie.shoppy.domain.repositories.CartRepository
import javax.inject.Inject

class CartRepoImpl @Inject constructor(private val dao: ShoppyDao): CartRepository {
    override suspend fun addProductToCart(product: Product) {
        val item = Cart(
            productId = product.id
        )
        dao.addToCart(item)
    }

    override suspend fun removeProductFromCart(productId: String) {
        dao.removeFromCart(productId)
    }

    override suspend fun getCartItems() = dao.getAllCartItems()

    override suspend fun incrementQuantity(id: String) = dao.incrementQuantity(id)

    override suspend fun decrementQuantity(id: String) = dao.decrementQuantity(id)

    override suspend fun getProductById(productId: String): Product {
        return dao.getProductById(productId)
    }
}