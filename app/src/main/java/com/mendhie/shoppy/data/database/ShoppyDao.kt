package com.mendhie.shoppy.data.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.mendhie.shoppy.domain.models.Cart
import com.mendhie.shoppy.domain.models.CartProduct
import com.mendhie.shoppy.domain.models.Category
import com.mendhie.shoppy.domain.models.Product
import com.mendhie.shoppy.domain.models.User

@Dao
interface ShoppyDao {

    /*
    queries for user
     */
    @Insert(onConflict = REPLACE)
    suspend fun insertUser(user: User)

    @Query("SELECT * FROM user_table")
    fun getUser(): LiveData<User>

    @Query("DELETE FROM user_table")
    suspend fun deleteUser()


    /*
    queries for carts
     */
    @Insert(onConflict = REPLACE)
    suspend fun insertCarts(carts: List<Cart>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToCart(cartItem: Cart)

    @Query("DELETE FROM cart_table")
    suspend fun deleteAllCarts()

    @Query("DELETE FROM cart_table WHERE productId = :id")
    suspend fun deleteCart(id: String)

    @Query("DELETE FROM cart_table WHERE productId = :id")
    suspend fun removeFromCart(id: String)

    @Query("UPDATE cart_table SET quantity = quantity + 1 WHERE productId = :id")
    suspend fun incrementQuantity(id: String)

    @Query("UPDATE cart_table SET quantity = quantity - 1 WHERE productId = :id AND quantity > 1")
    suspend fun decrementQuantity(id: String)

    @Query("SELECT * FROM cart_table INNER JOIN product_table " +
            "ON cart_table.productId = product_table.id")
    suspend fun getAllCartItems(): List<CartProduct>


    /*
    queries for products
     */
    @Insert(onConflict = REPLACE)
    suspend fun insertProducts(vararg products: Product)

    @Query("SELECT * FROM product_table WHERE category = :category")
    fun getProducts(category: String): LiveData<List<Product>>

    @Query("SELECT * FROM product_table WHERE id = :productId")
    fun getProductById(productId: String): Product

    @Query("DELETE FROM product_table" )
    suspend fun deleteProducts()


    /*
    queries for categories
     */
    @Insert(onConflict = REPLACE)
    suspend fun insertCategories(vararg categories: Category)

    @Query("SELECT * FROM category_table")
    fun getCategories(): LiveData<List<Category>>

    @Query("DELETE FROM category_table")
    suspend fun deleteCategories()
}
