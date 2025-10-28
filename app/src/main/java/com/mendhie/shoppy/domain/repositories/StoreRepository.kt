package com.mendhie.shoppy.domain.repositories

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.mendhie.shoppy.domain.models.Category
import com.mendhie.shoppy.domain.models.LoginDetails
import com.mendhie.shoppy.domain.models.LoginResponse
import com.mendhie.shoppy.domain.models.Product
import com.mendhie.shoppy.domain.models.User
import com.mendhie.shoppy.domain.models.UserFull
import com.mendhie.shoppy.domain.models.UserResponse

interface StoreRepository {

    fun login(loginDetails: LoginDetails)

    fun signup(user: UserFull)

    fun getUserFromDb(): LiveData<User>

    fun getCategories(): LiveData<List<Category>>

    fun saveCategoriesToDb(categories: List<Category>)

    fun getProducts(category: String): LiveData<List<Product>>

    fun getProductById(productId: String): Product

    fun saveProductsToDb(products: List<Product>)

    fun getUserData(): MutableLiveData<UserResponse>

    fun logout()

    fun getLoginData(): MutableLiveData<LoginResponse>

    fun resetLogin()

}