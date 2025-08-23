package com.akhil.finclutechtest.feature.money.presentation

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.akhil.finclutechtest.R
import com.akhil.finclutechtest.databinding.FragmentJsonViewBinding


//fragment for showing Json data
class FragmentJsonView  : Fragment(R.layout.fragment_json_view){
    private  var _binding: FragmentJsonViewBinding? =null
    val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentJsonViewBinding.bind(view)
        // will get json string from arguments
        val json = arguments?.getString("json") ?: ""
        binding.txtJson.text = json

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}