package com.mendhie.domain.repositories

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

interface StoreRepository {

    fun login(loginDetails: com.mendhie.domain.models.LoginDetails)

    fun signup(user: com.mendhie.domain.models.UserFull)

    fun getUserFromDb(): LiveData<com.mendhie.domain.models.User>

    fun getCategories(): LiveData<List<com.mendhie.domain.models.Category>>

    fun saveCategoriesToDb(categories: List<com.mendhie.domain.models.Category>)

    fun getProducts(category: String): LiveData<List<com.mendhie.domain.models.Product>>

    fun getProductById(productId: String): com.mendhie.domain.models.Product

    fun saveProductsToDb(products: List<com.mendhie.domain.models.Product>)

    fun getUserData(): MutableLiveData<com.mendhie.domain.models.UserResponse>

    fun logout()

    fun getLoginData(): MutableLiveData<com.mendhie.domain.models.LoginResponse>

    fun resetLogin()
}