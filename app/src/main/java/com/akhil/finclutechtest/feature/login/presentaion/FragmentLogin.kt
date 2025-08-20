package com.akhil.finclutechtest.feature.login.presentaion

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.swiperefreshlayout.widget.CircularProgressDrawable
import com.akhil.finclutechtest.R
import com.akhil.finclutechtest.core.util.showError
import com.akhil.finclutechtest.databinding.FragmentLoginBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FragmentLogin:Fragment(R.layout.fragment_login) {

    private val viewModel: LoginViewModel by viewModels()

     var _binding: FragmentLoginBinding? =null

    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentLoginBinding.bind(view)
        binding.btnSignIn.setOnClickListener { startLogin() }



    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        initObservers()
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun validateUserName(userName: String): Boolean = userName.isNotBlank() && userName.length > 0

    fun validatePassword(password: String): Boolean = password.isNotEmpty() && password.length > 3

    fun startLogin() {
        val userName = binding.edtEmail.editText?.text.toString()
        val password = binding.edtPassword.editText?.text.toString()

        when {
            !validateUserName(userName) -> {
                binding.btnSignIn.showError("Please enter a valid User Name!")
            }

            !validatePassword(password) -> {
                binding.btnSignIn.showError("Please enter a valid Password!")
            }

            else -> {
                loginUser(userName, password)
            }
        }

    }

    private fun loginUser(userName: String, password: String) {

        showButtonLoading()
        viewModel.doLogin(userName, password)


    }

    fun initObservers()
    {

        viewModel.loginResult.observe(this) { response ->
            hideButtonLaoding()
            when {
                response.success -> {
                    gotoMainScreen()
                }
                else -> {
                    binding.btnSignIn.showError("Login failed. Please enter valid credentials")

                }
            }
        }
    }

    private fun gotoMainScreen() {
        findNavController().navigate(R.id.action_login_to_send_money)
    }


    fun showButtonLoading() {
        if (isAdded) {
            binding.btnSignIn.isEnabled = false
            binding.btnSignIn.text = "Loading..."
            binding.btnSignIn.icon = CircularProgressDrawable(requireActivity()).apply {
                strokeWidth = 5f
                centerRadius = 12f
                setColorSchemeColors(Color.WHITE)
                start()
            }
        }
    }

    fun hideButtonLaoding() {
        binding.btnSignIn.text = "Sign in"
        binding.btnSignIn.isEnabled = true
        binding.btnSignIn.icon = null
    }
}