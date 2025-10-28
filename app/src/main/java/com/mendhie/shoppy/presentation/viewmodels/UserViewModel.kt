package com.mendhie.shoppy.presentation.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mendhie.shoppy.data.manager.AuthManager
import com.mendhie.shoppy.domain.models.LoginDetails
import com.mendhie.shoppy.domain.models.LoginResponse
import com.mendhie.shoppy.domain.models.UserFull
import com.mendhie.shoppy.domain.models.UserResponse
import com.mendhie.shoppy.domain.repositories.StoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(private val repo: StoreRepository,  private val authManager: AuthManager): ViewModel() {
    val userResponse: MutableLiveData<UserResponse> = repo.getUserData()
    val loginResponse: MutableLiveData<LoginResponse> = repo.getLoginData()

    val user = repo.getUserFromDb()

    fun signup(userFull: UserFull){
        repo.signup(userFull)
    }

    fun login(loginDetails: LoginDetails){
        repo.login(loginDetails)
    }

    fun logout(){
        authManager.logout()
        repo.logout()
    }

    fun resetLogin(){
        repo.resetLogin()
    }
}