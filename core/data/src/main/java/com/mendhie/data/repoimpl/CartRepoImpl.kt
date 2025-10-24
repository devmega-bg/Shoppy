package com.mendhie.data.repoimpl

import com.mendhie.storage.database.ShoppyDao
import com.mendhie.domain.repositories.CartRepository
import javax.inject.Inject

class CartRepoImpl @Inject constructor(private val dao: ShoppyDao): CartRepository {
    override suspend fun addProductToCart(product: com.mendhie.domain.models.Product) {
        val item = com.mendhie.domain.models.Cart(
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

    override suspend fun getProductById(productId: String): com.mendhie.domain.models.Product {
        return dao.getProductById(productId)
    }
}