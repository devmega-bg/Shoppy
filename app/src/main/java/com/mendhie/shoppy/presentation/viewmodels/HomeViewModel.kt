package com.mendhie.shoppy.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mendhie.domain.repositories.CartRepository
import com.mendhie.domain.repositories.StoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(private val repo: StoreRepository, private val cartRepository: CartRepository): ViewModel() {

    fun getCategories() = repo.getCategories()
}