package com.mendhie.shoppy.presentation.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mendhie.shoppy.R
import com.mendhie.shoppy.databinding.ItemCategoryBinding
import java.util.Locale

class CategoriesAdapter(private val listener: CategoryListener): RecyclerView.Adapter<CategoriesAdapter.CategoryItemViewHolder>() {
    var categories = listOf<com.mendhie.domain.models.Category>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryItemViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryItemViewHolder, position: Int) {
        holder.bindView(categories[position].name, position)
    }

    override fun getItemCount(): Int = categories.size

    fun updateCategories(updatedList: List<com.mendhie.domain.models.Category>){
        categories = updatedList
        notifyDataSetChanged()
    }

    inner class CategoryItemViewHolder(val binding: ItemCategoryBinding): RecyclerView.ViewHolder(binding.root){
        fun bindView(name: String, position: Int){
            binding.root.setOnClickListener {
                listener.onCategoryClick(name)
            }
            setBgColor(position)
            setIconImage(name)
            binding.txtName.text = name.replaceFirstChar {
                if (it.isLowerCase())
                    it.titlecase(Locale.getDefault())
                else
                    it.toString()
            }
        }

        fun setIconImage(name: String){
            when(name){
                "electronics" -> binding.imgIcon.setImageResource(com.mendhie.product.R.drawable.px_electronics)
                "jewelery" -> binding.imgIcon.setImageResource(com.mendhie.product.R.drawable.px_jewelry)
                "men's clothing" -> binding.imgIcon.setImageResource(com.mendhie.product.R.drawable.px_men_clothing)
                "women's clothing" -> binding.imgIcon.setImageResource(com.mendhie.product.R.drawable.px_women_clothing)
            }
        }

        fun setBgColor(position: Int){
            when (position) {
                0 -> binding.root.setBackgroundResource(R.drawable.bg_category_5)
                1 -> binding.root.setBackgroundResource(R.drawable.bg_category_2)
                2 -> binding.root.setBackgroundResource(R.drawable.bg_category_3)
                3 -> binding.root.setBackgroundResource(R.drawable.bg_category_4)
                4 -> binding.root.setBackgroundResource(R.drawable.bg_category_1)
                5 -> binding.root.setBackgroundResource(R.drawable.bg_category_6)
                6 -> binding.root.setBackgroundResource(R.drawable.bg_category_7)
                else -> binding.root.setBackgroundResource(R.drawable.bg_category_8)
            }
        }
    }

    interface CategoryListener {
        fun onCategoryClick(category: String)
    }
}