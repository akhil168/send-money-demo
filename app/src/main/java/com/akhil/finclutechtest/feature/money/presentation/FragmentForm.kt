package com.akhil.finclutechtest.feature.money.presentation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.akhil.finclutechtest.R
import com.akhil.finclutechtest.core.data.SharedViewModel
import com.akhil.finclutechtest.databinding.FragmentFormBinding
import com.akhil.finclutechtest.feature.money.presentation.adapter.AdapterSavedForm
import dagger.hilt.android.AndroidEntryPoint


//fragment for showing saved forms
@AndroidEntryPoint
class FragmentForm : Fragment() {

    private var _binding: FragmentFormBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ViewModelForm by viewModels()
    private val sharedViewModel: SharedViewModel by activityViewModels()

    private lateinit var adapter: AdapterSavedForm

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = AdapterSavedForm(emptyList())
        binding.rcForms.layoutManager = LinearLayoutManager(requireActivity())
        binding.rcForms.adapter = adapter
        initObserver()
//        viewModel.loadState()

    }

    fun initObserver()
    {

        //for language changes
        sharedViewModel.changeLang.observe(viewLifecycleOwner, Observer {
            (activity as AppCompatActivity).supportActionBar?.title = getString(R.string.view_request)
            adapter.notifyDataSetChanged()
        })

        //observer for showing saved forms
        viewModel.formState.observe(viewLifecycleOwner, Observer {

            adapter.updateData(it.forms)
        })

        viewModel.loadState()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
