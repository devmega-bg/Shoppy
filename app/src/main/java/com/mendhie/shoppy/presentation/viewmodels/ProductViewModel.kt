package com.mendhie.shoppy.presentation.viewmodels

import androidx.lifecycle.ViewModel
import com.mendhie.shoppy.domain.repositories.StoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(val repo: StoreRepository): ViewModel() {

    fun getCategories() = repo.getCategories()

    fun getProducts(category: String) = repo.getProducts(category)
}