package com.mendhie.shoppy.presentation.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.mendhie.shoppy.R
import com.mendhie.shoppy.databinding.FragmentCategoryBinding
import com.mendhie.domain.models.Product
import com.mendhie.shoppy.presentation.adapters.ProductsAdapter
import com.mendhie.shoppy.presentation.viewmodels.ProductViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CategoryFragment : Fragment(), ProductsAdapter.ProductListener {
    private lateinit var binding: FragmentCategoryBinding
    private lateinit var adapter: ProductsAdapter
    private val _tag = "CategoryAct"
    private val viewModel: ProductViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        // Inflate the layout for this fragment
        binding = FragmentCategoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val category: String = arguments?.getString("CATEGORY") ?: ""

        setIconImage(category)

        adapter = ProductsAdapter(this)
        binding.lstProduct.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.lstProduct.adapter = adapter
        getProducts()
    }


    private fun getProducts(){
        val category: String = arguments?.getString("CATEGORY") ?: ""
        Log.i(_tag, "getProducts: category- $category")
        viewModel.getProducts(category).observe(viewLifecycleOwner) { products ->
            updateProducts(
                products
            )
        }
    }

    private fun updateProducts(products: List<com.mendhie.domain.models.Product>){
        adapter.updateProducts(products)
    }

    private fun setIconImage(name: String){
        when(name){
            "electronics" -> binding.imgHome.setImageResource(R.drawable.px_electronics)
            "jewelery" -> binding.imgHome.setImageResource(R.drawable.px_jewelry)
            "men's clothing" -> binding.imgHome.setImageResource(R.drawable.px_men_clothing)
            "women's clothing" -> binding.imgHome.setImageResource(R.drawable.px_women_clothing)
        }
    }

    override fun onProductClick(product: com.mendhie.domain.models.Product) {
        val action = CategoryFragmentDirections.actionCategoryFragmentToProductFragment(product)
        findNavController().navigate(action)
    }

    override fun addToCart(product: com.mendhie.domain.models.Product) {
        viewModel.addToCart(product)
        Snackbar.make(requireView(), "${product.title} added to cart!", Snackbar.LENGTH_SHORT).show()
    }

}