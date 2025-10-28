package com.mendhie.data.repoimpl

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.mendhie.domain.repositories.StoreRepository
import com.mendhie.storage.database.ShoppyDao
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

class StoreRepoImpl @Inject constructor(val dao: ShoppyDao, val scope: CoroutineScope):
    StoreRepository {
    private val TAG = "StoreRepository"
    val _userData = MutableLiveData<com.mendhie.domain.models.UserResponse>()
    val _loginData = MutableLiveData<com.mendhie.domain.models.LoginResponse>()

    override fun login(loginDetails: com.mendhie.domain.models.LoginDetails){
        com.mendhie.networking.StoreApi.storeApi.login(loginDetails).enqueue(object :
            Callback<com.mendhie.domain.models.LoginAuth> {
            override fun onResponse(call: Call<com.mendhie.domain.models.LoginAuth>, response: Response<com.mendhie.domain.models.LoginAuth>) {
                if(response.code()==200 && !response.body()!!.token.isEmpty()){
                    Log.i(TAG, "onResponse: auth- $response")
                    _loginData.value =
                        com.mendhie.domain.models.LoginResponse(200, response.body()!!.token)
                }
                else{
                    Log.i(TAG, "onResponse: auth- $response")
                    _loginData.value = com.mendhie.domain.models.LoginResponse(
                        response.code(),
                        response.message()
                    )
                }
            }

            override fun onFailure(call: Call<com.mendhie.domain.models.LoginAuth>, t: Throwable) {
                Log.d(TAG, "onFailure: ${t.localizedMessage}")
                _loginData.value =
                    com.mendhie.domain.models.LoginResponse(404, t.localizedMessage!!.toString())
            }
        })
    }

    override fun signup(user: com.mendhie.domain.models.UserFull){
        com.mendhie.networking.StoreApi.storeApi.createUser(user).enqueue(object :
            Callback<com.mendhie.domain.models.User> {
            override fun onResponse(call: Call<com.mendhie.domain.models.User>, response: Response<com.mendhie.domain.models.User>) {
                if(response.code()==200 || response.code()==201){
                    val body = response.body()!!
                    body.name = user.name
                    scope.launch {
                        dao.insertUser(body)
                    }
                    _userData.value = com.mendhie.domain.models.UserResponse(200, "OK", body)
                    Log.i(TAG, "onResponse:200 auth- ${response.body()}")
                }
                else{
                    Log.i(TAG, "onResponse:401 auth- ${response}")
                    _userData.value = com.mendhie.domain.models.UserResponse(
                        401,
                        response.body().toString(),
                        null
                    )
                }
            }
            override fun onFailure(call: Call<com.mendhie.domain.models.User>, t: Throwable) {
                //binding.btnLogin.isEnabled = true
                Log.d(TAG, "onFailure: ${t.localizedMessage}")
                _userData.value =
                    com.mendhie.domain.models.UserResponse(404, t.localizedMessage!!, null)
            }
        })
    }

    override fun getUserFromDb(): LiveData<com.mendhie.domain.models.User> {
        return dao.getUser()
    }



    override fun getCategories(): LiveData<List<com.mendhie.domain.models.Category>> {
        com.mendhie.networking.StoreApi.storeApi.getCategories().enqueue(object : Callback<List<String>> {
            override fun onResponse(call: Call<List<String>>, response: Response<List<String>>) {
                Log.i(TAG, "onResponse: ${response.body()}")
                if(response.body()!=null){
                    val categories = response.body()!!.map { name ->
                        com.mendhie.domain.models.Category(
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

    override fun saveCategoriesToDb(categories: List<com.mendhie.domain.models.Category>) {
        scope.launch {dao.insertCategories(*categories.toTypedArray())}
    }

    override fun getProducts(category: String): LiveData<List<com.mendhie.domain.models.Product>> {
        com.mendhie.networking.StoreApi.storeApi.getProducts(category).enqueue(object : Callback<List<com.mendhie.domain.models.Product>> {
            override fun onResponse(call: Call<List<com.mendhie.domain.models.Product>>, response: Response<List<com.mendhie.domain.models.Product>>) {
                Log.i(TAG, "onResponse: ${response.body()}")
                if(response.body()!=null){
                    val products: List<com.mendhie.domain.models.Product> = response.body()!!
                    saveProductsToDb(products)
                }
            }
            override fun onFailure(call: Call<List<com.mendhie.domain.models.Product>>, t: Throwable) {
                Log.d(TAG, "onFailure: ${t.localizedMessage}")
            }
        })

        return dao.getProducts(category)
    }

    override fun getProductById(productId: String): com.mendhie.domain.models.Product {
        return dao.getProductById(productId)
    }

    override fun saveProductsToDb(products: List<com.mendhie.domain.models.Product>) {
        scope.launch {dao.insertProducts(*products.toTypedArray())}
    }

    override fun getUserData(): MutableLiveData<com.mendhie.domain.models.UserResponse> {
        return _userData
    }

    override fun logout() {
        scope.launch {
            dao.deleteUser()
        }
    }

    override fun getLoginData(): MutableLiveData<com.mendhie.domain.models.LoginResponse> {
        return _loginData
    }
}