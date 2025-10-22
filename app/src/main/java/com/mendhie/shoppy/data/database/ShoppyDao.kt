package com.mendhie.shoppy.data.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.mendhie.shoppy.domain.models.Cart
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

    @Query("DELETE FROM cart_table")
    suspend fun deleteAllCarts()

    @Query("DELETE FROM cart_table WHERE productId = :id")
    suspend fun deleteCart(id: String)


    /*
    queries for products
     */
    @Insert(onConflict = REPLACE)
    suspend fun insertProducts(vararg products: Product)

    @Query("SELECT * FROM product_table WHERE category = :category")
    fun getProducts(category: String): LiveData<List<Product>>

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
