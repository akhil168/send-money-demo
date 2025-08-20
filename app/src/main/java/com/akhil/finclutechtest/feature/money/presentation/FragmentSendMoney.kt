package com.akhil.finclutechtest.feature.money.presentation

import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import com.akhil.finclutechtest.R
import com.akhil.finclutechtest.databinding.FragmentSendMoneyBinding
import com.akhil.finclutechtest.feature.login.presentaion.LoginViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FragmentSendMoney : Fragment(R.layout.fragment_send_money) {
    private  var _binding: FragmentSendMoneyBinding? =null

    val binding get() = _binding!!

    private val viewModel: ViewModelSendMoney by viewModels()


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSendMoneyBinding.bind(view)
        initObservers()
        viewModel.loadData(requireContext())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun initObservers()
    {
        viewModel.users.observe(viewLifecycleOwner, Observer {

        })
    }
}