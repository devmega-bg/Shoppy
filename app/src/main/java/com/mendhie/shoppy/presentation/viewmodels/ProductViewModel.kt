package com.mendhie.shoppy.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mendhie.shoppy.domain.models.Product
import com.mendhie.shoppy.domain.repositories.CartRepository
import com.mendhie.shoppy.domain.repositories.StoreRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(private val repo: StoreRepository, private val cartRepository: CartRepository): ViewModel() {

    fun getCategories() = repo.getCategories()

    fun getProducts(category: String) = repo.getProducts(category)

    fun addToCart(product: Product) {
        viewModelScope.launch {
            cartRepository.addProductToCart(product)
        }
    }
}