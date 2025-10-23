package com.mendhie.shoppy.presentation.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mendhie.shoppy.domain.models.Cart
import com.mendhie.shoppy.domain.models.CartProduct
import com.mendhie.shoppy.domain.models.Product
import com.mendhie.shoppy.domain.repositories.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel@Inject constructor(private val cartRepository: CartRepository): ViewModel() {
    private val _Carts = MutableLiveData<List<CartProduct>>()
    val cartItems: LiveData<List<CartProduct>> = _Carts

    fun loadCart() {
        viewModelScope.launch {
            _Carts.value = cartRepository.getCartItems()
        }
    }

    fun increment(itemId: String) {
        viewModelScope.launch {
            cartRepository.incrementQuantity(itemId)
            loadCart()
        }
    }

    fun decrement(itemId: String) {
        viewModelScope.launch {
            cartRepository.decrementQuantity(itemId)
            loadCart()
        }
    }

    fun getProductById(productId: String, onResult: (Product) -> Unit) {
        viewModelScope.launch {
            val product = cartRepository.getProductById(productId)
            onResult(product)
        }
    }

    fun removeItem(itemId: String) {
        viewModelScope.launch {
            cartRepository.removeProductFromCart(itemId)
            loadCart()
        }
    }
}