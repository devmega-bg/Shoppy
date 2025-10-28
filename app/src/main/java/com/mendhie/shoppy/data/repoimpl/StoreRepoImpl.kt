package com.mendhie.shoppy.data.repoimpl

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.mendhie.shoppy.data.database.ShoppyDao
import com.mendhie.shoppy.data.remote.StoreApi
import com.mendhie.shoppy.domain.models.Category
import com.mendhie.shoppy.domain.models.LoginAuth
import com.mendhie.shoppy.domain.models.LoginDetails
import com.mendhie.shoppy.domain.models.LoginResponse
import com.mendhie.shoppy.domain.models.Product
import com.mendhie.shoppy.domain.models.User
import com.mendhie.shoppy.domain.models.UserFull
import com.mendhie.shoppy.domain.models.UserResponse
import com.mendhie.shoppy.domain.repositories.StoreRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

class StoreRepoImpl @Inject constructor(val dao: ShoppyDao, val scope: CoroutineScope): StoreRepository {
    private val TAG = "StoreRepository"
    val _userData = MutableLiveData<UserResponse>()
    val _loginData = MutableLiveData<LoginResponse>()

    override fun login(loginDetails: LoginDetails){
        StoreApi.storeApi.login(loginDetails).enqueue(object :
            Callback<LoginAuth> {
            override fun onResponse(call: Call<LoginAuth>, response: Response<LoginAuth>) {
                if(response.code()==200 && response.body()!!.token.isNotEmpty()){
                    Log.i(TAG, "onResponse: auth- $response")
                    _loginData.value =
                        LoginResponse(200, response.body()!!.token)
                }
                else{
                    Log.i(TAG, "onResponse: auth- $response")
                    _loginData.value = LoginResponse(
                        response.code(),
                        response.message()
                    )
                }
            }

            override fun onFailure(call: Call<LoginAuth>, t: Throwable) {
                Log.d(TAG, "onFailure: ${t.localizedMessage}")
                _loginData.value =
                    LoginResponse(404, t.localizedMessage!!.toString())
            }
        })
    }

    override fun signup(user: UserFull){
        StoreApi.storeApi.createUser(user).enqueue(object :
            Callback<User> {
            override fun onResponse(call: Call<User>, response: Response<User>) {
                if(response.code()==200 || response.code()==201){
                    val body = response.body()!!
                    body.name = user.name
                    scope.launch {
                        dao.insertUser(User(user.id, user.email, user.username, null, user.name))
                    }
                    _userData.value = UserResponse(200, "OK", body)
                    Log.i(TAG, "onResponse:200 auth- ${response.body()}")
                }
                else{
                    Log.i(TAG, "onResponse:401 auth- ${response}")
                    _userData.value = UserResponse(
                        401,
                        response.body().toString(),
                        null
                    )
                }
            }
            override fun onFailure(call: Call<User>, t: Throwable) {
                Log.d(TAG, "onFailure: ${t.localizedMessage}")
                _userData.value =
                    UserResponse(404, t.localizedMessage!!, null)
            }
        })
    }

    override fun getUserFromDb(): LiveData<User> {
        return dao.getUser()
    }

    override fun getCategories(): LiveData<List<Category>> {
        StoreApi.storeApi.getCategories().enqueue(object : Callback<List<String>> {
            override fun onResponse(call: Call<List<String>>, response: Response<List<String>>) {
                Log.i(TAG, "onResponse: ${response.body()}")
                if(response.body()!=null){
                    val categories = response.body()!!.map { name ->
                        Category(
                            name
                        )
                    }
                    saveCategoriesToDb(categories)
                }
            }
            override fun onFailure(call: Call<List<String>>, t: Throwable) {
                Log.i(TAG, "onFailure: ${t.localizedMessage}")
            }
        })
        return dao.getCategories()
    }

    override fun saveCategoriesToDb(categories: List<Category>) {
        scope.launch {dao.insertCategories(*categories.toTypedArray())}
    }

    override fun getProducts(category: String): LiveData<List<Product>> {
        StoreApi.storeApi.getProducts(category).enqueue(object : Callback<List<Product>> {
            override fun onResponse(call: Call<List<Product>>, response: Response<List<Product>>) {
                Log.i(TAG, "onResponse: ${response.body()}")
                if(response.body()!=null){
                    val products: List<Product> = response.body()!!
                    saveProductsToDb(products)
                }
            }
            override fun onFailure(call: Call<List<Product>>, t: Throwable) {
                Log.d(TAG, "onFailure: ${t.localizedMessage}")
            }
        })

        return dao.getProducts(category)
    }

    override fun getProductById(productId: String): Product {
        return dao.getProductById(productId)
    }

    override fun saveProductsToDb(products: List<Product>) {
        scope.launch {dao.insertProducts(*products.toTypedArray())}
    }

    override fun getUserData(): MutableLiveData<UserResponse> {
        return _userData
    }

    override fun logout() {
        scope.launch {
            dao.deleteUser()
        }
    }

    override fun getLoginData(): MutableLiveData<LoginResponse> {
        return _loginData
    }

    override fun resetLogin() {
        _userData.value = null
        _loginData.value = null
    }
}