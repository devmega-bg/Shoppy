package com.mendhie.shoppy.presentation.fragments

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.mendhie.shoppy.R
import com.mendhie.shoppy.presentation.adapters.CategoriesAdapter
import com.mendhie.shoppy.databinding.FragmentHomeBinding
import com.mendhie.shoppy.presentation.viewmodels.HomeViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment(), CategoriesAdapter.CategoryListener {
    private val _tag = "HomeFrag"
    lateinit var binding: FragmentHomeBinding
    private lateinit var adapter: CategoriesAdapter
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(_tag, "onCreated")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        adapter = CategoriesAdapter(this)
        binding.lstCategory.layoutManager = GridLayoutManager(context, 2)
        binding.lstCategory.adapter = adapter

        viewModel.getCategories().observe(viewLifecycleOwner) { categories ->
            updateCategories(categories)
        }
    }

    private fun updateCategories(categories: List<com.mendhie.domain.models.Category>) {
        adapter.updateCategories(categories)
    }

    override fun onCategoryClick(category: String) {
        val bundle = Bundle().apply {
            putString("CATEGORY", category)
        }
        findNavController().navigate(
            com.mendhie.product.R.id.nav_graph_product,
            bundle
        )
    }
}