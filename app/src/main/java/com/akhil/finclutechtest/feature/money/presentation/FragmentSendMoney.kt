package com.akhil.finclutechtest.feature.money.presentation

import android.content.Context
import android.os.Bundle
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.akhil.finclutechtest.R
import com.akhil.finclutechtest.core.data.SharedViewModel
import com.akhil.finclutechtest.core.util.Util
import com.akhil.finclutechtest.core.util.Util.generateRandomCode
import com.akhil.finclutechtest.core.util.constants
import com.akhil.finclutechtest.core.util.showError
import com.akhil.finclutechtest.core.util.showSuccess
import com.akhil.finclutechtest.databinding.FragmentSendMoneyBinding
import com.akhil.finclutechtest.feature.money.data.FormData
import com.akhil.finclutechtest.feature.money.presentation.adapter.AdapterFields
import com.example.example.Label
import com.example.example.RequiredFields
import com.example.example.Services
import com.google.gson.Gson
import dagger.hilt.android.AndroidEntryPoint
import java.lang.Exception


//fragment for send money form with validations and dynamic ui
@AndroidEntryPoint
class FragmentSendMoney : Fragment(R.layout.fragment_send_money) {
    private  var _binding: FragmentSendMoneyBinding? =null
    private  lateinit var adapterFields: AdapterFields
    private  var fields =  ArrayList<RequiredFields>()
    val binding get() = _binding!!

    private val viewModel: ViewModelSendMoney by viewModels()

    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentSendMoneyBinding.bind(view)
        initObservers()
        initViews()
        viewModel.loadData(requireContext())
    }

    fun initViews()
    {
        adapterFields = AdapterFields(fields)

        binding.rcViews.layoutManager = LinearLayoutManager(requireContext())
        binding.rcViews.adapter = adapterFields

        binding.btnSend.setOnClickListener{

            var errorFields = fields.firstOrNull { !it.isValid }

            if(checkValidations(errorFields))
            {
                saveFormData()
            }
        }



    }

    fun checkValidations(errorFields: RequiredFields?):Boolean
    {
        //getting current selected language
        val currentLang = AppCompatDelegate.getApplicationLocales().toLanguageTags()


        //check services selection
        if(binding.sprServices.text.isEmpty())
        {
            binding.btnSend.showError( "${requireActivity().getString(R.string.select_option) } Service")
            return  false
        }

        //check provider selection
        if(binding.sprProvider.text.isEmpty())
        {
            binding.btnSend.showError( "${requireActivity().getString(R.string.select_option) } Provider")
            return  false
        }

        //check for  dynamic field validation
        if(errorFields!=null)
        {

            if(errorFields.type == constants.SPINNER)
            {
                binding.btnSend.showError( requireActivity().getString(R.string.select_option) +" "
                        + if(currentLang == "ar")  errorFields.label!!.ar else  errorFields.label!!.en )

            }else {
                var msg = ""

                msg = when {
                    errorFields.validation_error_message!!.isJsonObject -> {

                        val lbl = Gson().fromJson(
                            errorFields.validation_error_message,
                            Label::class.java
                        )
                        if (currentLang == "ar") lbl.ar!! else lbl.en!!

                    }

                    errorFields.validation_error_message!!.isJsonPrimitive -> {
                        errorFields.validation_error_message!!.asString
                    }

                    else -> msg
                }

                binding.btnSend.showError(msg.ifEmpty { requireActivity().getString(R.string.fill_details) })

                try {
                    focusOnError(fields.indexOf(errorFields))
                } catch (e: Exception) {

                }
            }

            return false
        }else

        {
            return true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun initObservers()
    {
        // observer for  loading json from assets
        viewModel.paymentInfo.observe(viewLifecycleOwner, Observer {

            setServiceDropDown(it.services)

        })

        sharedViewModel.changeLang.observe(viewLifecycleOwner, Observer {

            refreshLan()

        })
    }


    //service dropdown implementation
    fun setServiceDropDown(services: ArrayList<Services>)
    {

        val adapter = ArrayAdapter(
            requireActivity(),
            android.R.layout.simple_spinner_dropdown_item,
            services.map { it.label?.en?:"" }
        )

        binding.sprServices.setAdapter(adapter)

        binding.sprServices.setOnItemClickListener { parent, view, position, id ->
            val selectedName = parent.getItemAtPosition(position).toString()
            val selectedItem = services.firstOrNull { it.label?.en == selectedName }
            binding.sprProvider.setText("")
            binding.sprProvider.setAdapter(null)
            if(selectedItem!=null) {
                binding.sprProvider.setText("", false)
                clearDynamicViews()
                setProviderDropDown(selectedItem)
            }
        }
    }

    //provider dropdown implementation

    fun setProviderDropDown(data: Services)
    {
        val adapter = ArrayAdapter(
            requireActivity(),
            android.R.layout.simple_spinner_dropdown_item,
            data.providers.map { it.name?:"" }
        )

        binding.sprProvider.setAdapter(adapter)

        binding.sprProvider.setOnItemClickListener { parent, view, position, id ->
            val selectedName = parent.getItemAtPosition(position).toString()
            val selectedItem = data.providers.firstOrNull{ it.name == selectedName }
            clearDynamicViews()
            adapterFields.updateData(selectedItem!!.required_fields)

//            setProviderDropDown(selectedItem)
        }

    }

    //refresing for language change
    fun refreshLan()
    {
        binding.txtCaption1.text = requireActivity().getString(R.string.services)
        binding.txtCaption2.text = requireActivity().getString(R.string.providers)
        binding.btnSend.text = requireActivity().getString(R.string.send)
        binding.dropdownProvider.hint = requireActivity().getString(R.string.select_option)
        binding.dropdownService.hint = requireActivity().getString(R.string.select_option)
        (activity as AppCompatActivity).supportActionBar?.title = getString(R.string.send_money_app)


        adapterFields.notifyDataSetChanged()
    }




    //function to scroll and focus on the edittext which has validation error
    fun focusOnError(position: Int) {
        binding.rcViews.post {
            binding.rcViews.smoothScrollToPosition(position)

            binding.rcViews.postDelayed({
                val holder = binding.rcViews.findViewHolderForAdapterPosition(position)
                if (holder is AdapterFields.EditTextViewHolder) {
                    holder.editBinding.edtText.requestFocus()

                    // show keyboard
                    val imm =  binding.rcViews.context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.showSoftInput(holder.editBinding.edtText, InputMethodManager.SHOW_IMPLICIT)
                }
            }, 200)
        }
    }


    //save form data after successfull validation
    fun saveFormData()
    {

        //adding selected service  from recycleradapter
        viewModel.dataToSave["service"]=binding.sprServices.text.toString()

        //adding selected provider  from recycleradapter
        viewModel.dataToSave["provider"]=binding.sprProvider.text.toString()

        //adding values from recycleradapter
        fields.forEach()
        {
            viewModel.dataToSave[it.name!!]=it.value!!
        }


        //generateRandomCode will generate a 5 digit alpha numerical for request id
        val  form = FormData(generateRandomCode(),viewModel.dataToSave["service"]!!.toString(),
            viewModel.dataToSave["provider"]!!.toString(),viewModel.dataToSave["amount"]!!,
            viewModel.dataToSave.toString())

        viewModel.addForm(form)

        viewModel.state.observe(viewLifecycleOwner, Observer { state ->

            binding.btnSend.showSuccess("Data Saved")
            clearSelection()
            findNavController().navigate(R.id.viewFormFragment)

    })
        }


    //after save clear the form
    fun clearSelection()
    {

        binding.sprServices.setText("", false)
        binding.sprProvider.setText("", false)
        clearDynamicViews()
    }

    //clear only dynamically populated views
    fun clearDynamicViews()
    {
        fields.forEach {
            it.value =""
            it.isValid =false
        }
        adapterFields.updateData(emptyList())
    }
}