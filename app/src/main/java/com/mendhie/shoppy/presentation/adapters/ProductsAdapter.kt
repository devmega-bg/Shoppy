package com.mendhie.shoppy.presentation.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.mendhie.shoppy.databinding.ItemProductBinding
import com.mendhie.domain.models.Product
import java.util.Locale

class ProductsAdapter(val productListener: ProductListener) : RecyclerView.Adapter<ProductsAdapter.ProductItemViewHolder>() {
    var products = listOf<com.mendhie.domain.models.Product>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductItemViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductItemViewHolder, position: Int) {
        holder.bindView(products[position], position)
    }

    override fun getItemCount(): Int = products.size

    fun updateProducts(updatedList: List<com.mendhie.domain.models.Product>){
        products = updatedList
        notifyDataSetChanged()
    }

    inner class ProductItemViewHolder(val binding: ItemProductBinding): RecyclerView.ViewHolder(binding.root){
        fun bindView(product: com.mendhie.domain.models.Product, position: Int){
            binding.root.setOnClickListener {
                productListener.onProductClick(product)
            }
            binding.txtName.text = product.title.replaceFirstChar {
                if (it.isLowerCase())
                    it.titlecase(Locale.getDefault())
                else
                    it.toString()
            }
            binding.txtPrice.text = "$${product.price}"
            Glide.with(binding.root.context)
                .load(product.image)
                .into(binding.imgIcon)

            binding.imgAdd.setOnClickListener{
                productListener.addToCart(product)
            }
        }
    }

    interface ProductListener {
        fun onProductClick(product: com.mendhie.domain.models.Product)

        fun addToCart(product: com.mendhie.domain.models.Product)
    }
}