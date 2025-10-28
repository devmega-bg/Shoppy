package com.mendhie.account.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.snackbar.Snackbar
import com.mendhie.account.R
import com.mendhie.account.databinding.FragmentLoginBinding
import com.mendhie.account.viewmodels.UserViewModel
import com.mendhie.data.managers.AuthManager
import com.mendhie.domain.models.LoginDetails
import com.mendhie.domain.models.LoginResponse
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
        binding.txtSignup.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_signupFragment)
        }

        viewModel.loginResponse.observe(viewLifecycleOwner) { loginResponse ->
            updateStatus(loginResponse)
        }
    }

    private fun updateStatus(loginResponse: LoginResponse) {
        binding.btnLogin.isEnabled = true
        if (loginResponse.code == 200) {
            introManager.setLogin(true)
            Toast.makeText(requireContext(), "Login successful", Toast.LENGTH_SHORT).show()
            viewModel.loginUser()
        } else {
            Log.i(tag, "Auth failed: $loginResponse")
            Toast.makeText(requireContext(), "${loginResponse.code}: ${loginResponse.message}", Toast.LENGTH_SHORT).show()
        }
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
}