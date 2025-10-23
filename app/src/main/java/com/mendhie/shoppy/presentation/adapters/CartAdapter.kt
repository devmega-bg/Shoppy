package com.mendhie.shoppy.presentation.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.mendhie.shoppy.databinding.ItemCartBinding
import com.mendhie.shoppy.domain.models.Cart
import com.mendhie.shoppy.domain.models.CartProduct
import com.mendhie.shoppy.domain.models.Product
import com.mendhie.shoppy.presentation.viewmodels.CartViewModel

class CartAdapter(val viewModel: CartViewModel) : RecyclerView.Adapter<CartAdapter.CartItemViewHolder>() {
    private val TAG = "CartAdapt"
    private var carts = listOf<CartProduct>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartItemViewHolder {
        val binding = ItemCartBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CartItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CartItemViewHolder, position: Int) {
        holder.bindView(carts[position])
    }

    override fun getItemCount(): Int = carts.size

    fun updateCarts(updatedList: List<CartProduct>){
        carts = updatedList
        notifyDataSetChanged()
    }

    inner class CartItemViewHolder(val binding: ItemCartBinding): RecyclerView.ViewHolder(binding.root){
        var price = 0.0

        fun bindView(cart: CartProduct){

            binding.txtQuantity.text = cart.quantity.toString()
            price = cart.price
            val amount = cart.quantity * price
            binding.txtName.text = cart.title
            binding.txtPrice.text = String.format("\$%.2f", amount)
            Glide.with(binding.root.context)
                .load(cart.image)
                .into(binding.imgIcon)

            binding.imgAdd.setOnClickListener{
                /*cart.quantity += 1
                val amount = cart.quantity* price
                binding.txtQuantity.text = cart.quantity.toString()
                binding.txtPrice.text = String.format("\$%.2f", amount)*/

                viewModel.increment(cart.productId)

            }

            binding.imgSubtract.setOnClickListener {

                viewModel.decrement(cart.productId)
            }

            binding.imgRemove.setOnClickListener{
                /*cart.quantity -= 1
                val amount = cart.quantity* price
                binding.txtQuantity.text = cart.quantity.toString()
                binding.txtPrice.text = String.format("\$%.2f", amount)*/

                viewModel.removeItem(cart.productId)

            }
        }
    }
}