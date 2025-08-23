package com.akhil.finclutechtest.feature.login.presentaion

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.swiperefreshlayout.widget.CircularProgressDrawable
import com.akhil.finclutechtest.R
import com.akhil.finclutechtest.core.data.SharedViewModel
import com.akhil.finclutechtest.core.util.showError
import com.akhil.finclutechtest.databinding.FragmentLoginBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FragmentLogin:Fragment(R.layout.fragment_login) {

    private val viewModel: LoginViewModel by viewModels()

     var _binding: FragmentLoginBinding? =null
    private val sharedViewModel: SharedViewModel by activityViewModels()

    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentLoginBinding.bind(view)

        binding.btnSignIn.setOnClickListener { startLogin() }
        initObservers()


    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun validateUserName(userName: String): Boolean = userName.isNotBlank() && userName.length > 0

    fun validatePassword(password: String): Boolean = password.isNotEmpty() && password.length > 3


    //login starts with validations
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
       // observe login response . if it is success goto next page
        viewModel.loginResult.observe(viewLifecycleOwner, Observer {event ->
            event.getContentIfNotHandled()?.let {
                hideButtonLaoding()
                when {
                    it.success -> {
                        gotoMainScreen()

                    }
                    else -> {
                        binding.btnSignIn.showError("Login failed. Please enter valid credentials")

                    }
                }
            }
        })

        sharedViewModel.changeLang.observe(viewLifecycleOwner, Observer {
            refreshLan()
        })
    }

    // refresh view manually for user experience.
    fun refreshLan()
    {
        binding.txtCaption.text = requireActivity().getString(R.string.send_money_app)
        binding.txtCaption2.text = requireActivity().getString(R.string.welcome_msg)
        binding.edtEmail.hint = requireActivity().getString(R.string.email)
        binding.edtPassword.hint = requireActivity().getString(R.string.password)
        binding.btnSignIn.text = requireActivity().getString(R.string.sign_in)
        binding.txtTerms.text = requireActivity().getString(R.string.terms)
        (activity as AppCompatActivity).supportActionBar?.title = getString(R.string.sign_in)

    }

    private fun gotoMainScreen() {
        findNavController().navigate(R.id.action_login_to_send_money)
    }


    // button loding  for animation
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


    // button hide after animation
    fun hideButtonLaoding() {
        binding.btnSignIn.text = "Sign in"
        binding.btnSignIn.isEnabled = true
        binding.btnSignIn.icon = null
    }
}