package com.mendhie.account.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.NavOptions
import androidx.navigation.fragment.findNavController
import com.mendhie.account.R
import com.mendhie.account.databinding.FragmentAccountBinding
import com.mendhie.account.viewmodels.UserViewModel
import com.mendhie.data.managers.AuthManager
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class AccountFragment : Fragment() {
    private val TAG = "AccountFrag"
    lateinit var binding: FragmentAccountBinding
    private val viewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel.user.observe(this, {user -> Log.i(TAG, "onCreate: $user")})
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        // Inflate the layout for this fragment
        binding = FragmentAccountBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnLogout.setOnClickListener {
            viewModel.logout()
            findNavController().navigate(
                R.id.nav_graph_auth,
                null,
                NavOptions.Builder()
                    .setPopUpTo(findNavController().graph.id, true)
                    .build()
            )
        }
    }

    companion object{
        interface UserActivity{
            fun logout()
        }
    }
}