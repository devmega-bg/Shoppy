package com.mendhie.networking

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*

const val BASE_URL = "https://fakestoreapi.com/"
const val users = "users"
const val product = "products/"
const val products = "products/category/"
const val categories = "products/categories"
const val login = "auth/login"
const val carts = "carts"

val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .addConverterFactory(GsonConverterFactory.create())
    .build()

interface StoreApiService{
    @GET(users)
    fun getUser(): Call<com.mendhie.domain.models.User>

    @POST(login)
    fun login(@Body loginDetails: com.mendhie.domain.models.LoginDetails): Call<com.mendhie.domain.models.LoginAuth>

    @POST(users)
    fun createUser(@Body user: com.mendhie.domain.models.UserFull): Call<com.mendhie.domain.models.User>

    @PUT(users)
    fun updateUser(@Body user: com.mendhie.domain.models.UserFull): Call<com.mendhie.domain.models.User>

    @GET("$product{id}")
    fun getProduct(@Path("id") id: String): Call<com.mendhie.domain.models.Product>

    @GET("$products{category}")
    fun getProducts(@Path("category") category: String): Call<List<com.mendhie.domain.models.Product>>

    @GET(carts)
    fun getCart(): Call<List<com.mendhie.domain.models.Cart>>

    @GET(categories)
    fun getCategories(): Call<List<String>>
}

object StoreApi{
    val storeApi: StoreApiService by lazy {
        retrofit.create(StoreApiService::class.java)
    }
}