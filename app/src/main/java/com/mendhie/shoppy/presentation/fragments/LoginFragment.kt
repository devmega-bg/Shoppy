package com.mendhie.shoppy.presentation.fragments

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.mendhie.shoppy.R
import com.mendhie.shoppy.data.manager.AuthManager
import com.mendhie.shoppy.databinding.FragmentLoginBinding
import com.mendhie.shoppy.domain.models.LoginDetails
import com.mendhie.shoppy.domain.models.LoginResponse
import com.mendhie.shoppy.presentation.interfaces.AuthListener
import com.mendhie.shoppy.presentation.viewmodels.UserViewModel
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val viewModel: UserViewModel by viewModels()
    @Inject
    lateinit var introManager: AuthManager
    private val tag = "LoginFrag"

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
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnLogin.setOnClickListener { login() }
        if(introManager.signup()){

        }
        binding.txtSignup.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_signupFragment)
        }

        viewModel.loginResponse.observe(viewLifecycleOwner) { loginResponse ->
            loginResponse?.let {response->
                updateStatus(response)
            }
        }
    }

    private fun updateStatus(loginResponse: LoginResponse) {
        binding.btnLogin.isEnabled = true
        if (loginResponse.code == 200 || loginResponse.code == 201) {
            Toast.makeText(requireContext(), "Login successful", Toast.LENGTH_SHORT).show()
            introManager.setLogin(true)
            authListener?.login()
        } else {
            Log.i(tag, "Auth failed: $loginResponse")
            Toast.makeText(requireContext(), "${loginResponse.code}: Login Failed", Toast.LENGTH_SHORT).show()
        }
        viewModel.resetLogin()
    }

    private fun login() {
        /*if (!introManager.signup()) {
            Snackbar.make(binding.txtSignup, "Signup first", Snackbar.LENGTH_LONG).show()
            return
        }*/

        val username = binding.edtUsername.text.toString()
        val password = binding.edtPassword.text.toString()

        if (username.isEmpty()) {
            binding.edtUsername.error = "Enter username"
            return
        }
        if (password.isEmpty()) {
            binding.edtPassword.error = "Enter password"
            return
        }

        binding.btnLogin.isEnabled = false
        viewModel.login(LoginDetails(username, password))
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