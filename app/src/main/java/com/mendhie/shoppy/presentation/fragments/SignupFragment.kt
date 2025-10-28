package com.mendhie.shoppy.presentation.fragments

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.mendhie.shoppy.data.manager.AuthManager
import com.mendhie.shoppy.databinding.FragmentSignupBinding
import com.mendhie.shoppy.domain.models.Name
import com.mendhie.shoppy.domain.models.UserFull
import com.mendhie.shoppy.domain.models.UserResponse
import com.mendhie.shoppy.presentation.interfaces.AuthListener
import com.mendhie.shoppy.presentation.viewmodels.UserViewModel
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class SignupFragment : Fragment() {
    private var _binding: FragmentSignupBinding? = null
    private val binding get() = _binding!!
    private val viewModel: UserViewModel by viewModels()
    @Inject
    lateinit var introManager: AuthManager

    private val tag = "SignupFrag"

    private var authListener: AuthListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is AuthListener) {
            authListener = context
        } else {
            throw RuntimeException("$context must implement OnLogoutListener")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSignupBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSignup.setOnClickListener { signup() }

        viewModel.userResponse.observe(viewLifecycleOwner) { userResponse ->
            userResponse?.let {response->
                updateStatus(response)
            }
        }
    }

    private fun signup() {
        val fName = binding.edtFname.text.toString()
        val lName = binding.edtLname.text.toString()
        val email = binding.edtEmail.text.toString()
        val password = binding.edtPassword.text.toString()
        val username = binding.edtUsername.text.toString()

        if (fName.isEmpty()) {
            binding.edtFname.error = "Enter first name"
            return
        }
        if (lName.isEmpty()) {
            binding.edtLname.error = "Enter last name"
            return
        }
        if (email.isEmpty()) {
            binding.edtEmail.error = "Enter email"
            return
        }
        if (password.isEmpty()) {
            binding.edtPassword.error = "Provide password"
            return
        }
        if (username.isEmpty()) {
            binding.edtUsername.error = "Provide username"
            return
        }

        // Build minimal user data with default or placeholder address
        val name = Name(fName, lName)

        val userFull = UserFull(
            email = email,
            username = username,
            password = password,
            name = name,
            phone = "0000000000"
        )

        viewModel.signup(userFull)
    }

    private fun updateStatus(userResponse: UserResponse) {
        if (userResponse.code == 200 || userResponse.code == 201) {
            introManager.setSignup(true)
            introManager.setLogin(true)
            Toast.makeText(requireContext(), "Signup Successful", Toast.LENGTH_SHORT).show()
            authListener?.login()
        } else {
            Log.i(tag, "Signup failed: $userResponse")
            Toast.makeText(requireContext(), userResponse.message, Toast.LENGTH_SHORT).show()
        }
        viewModel.resetLogin()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onDetach() {
        super.onDetach()
        authListener = null
    }

}