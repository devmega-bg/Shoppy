package com.mendhie.shoppy.presentation.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.mendhie.domain.repositories.StoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(private val repo: StoreRepository): ViewModel() {
    val userResponse: MutableLiveData<com.mendhie.domain.models.UserResponse> = repo.getUserData()
    val loginResponse: MutableLiveData<com.mendhie.domain.models.LoginResponse> = repo.getLoginData()

    val user = repo.getUserFromDb()

    fun signup(userFull: com.mendhie.domain.models.UserFull){
        repo.signup(userFull)
    }

    fun login(loginDetails: com.mendhie.domain.models.LoginDetails){
        repo.login(loginDetails)
    }
}