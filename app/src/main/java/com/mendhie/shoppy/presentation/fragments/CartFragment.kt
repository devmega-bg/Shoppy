package com.mendhie.shoppy.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.mendhie.shoppy.databinding.FragmentCartBinding
import com.mendhie.shoppy.domain.models.Cart
import com.mendhie.shoppy.domain.models.CartProduct
import com.mendhie.shoppy.presentation.adapters.CartAdapter
import com.mendhie.shoppy.presentation.viewmodels.CartViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CartFragment : Fragment() {
    private lateinit var binding: FragmentCartBinding
    private lateinit var adapter: CartAdapter
    private val TAG = "CartFrag"
    private val viewModel: CartViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = CartAdapter(viewModel)

        binding.lstCart.layoutManager = LinearLayoutManager(context)
        binding.lstCart.adapter = adapter

        // Observe cart items
        viewModel.cartItems.observe(viewLifecycleOwner) { carts ->
            adapter.updateCarts(carts)
            updateTotalPrice(carts)
        }

        viewModel.loadCart()
    }

    private fun updateTotalPrice(carts: List<CartProduct>) {
        val total = carts.sumOf { it.price * it.quantity }
        //binding.tvTotalPrice.text = "Total: $${String.format("%.2f", total)}"
    }
}