package com.akhil.finclutechtest.feature.money.presentation.adapter

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.akhil.finclutechtest.R
import com.akhil.finclutechtest.databinding.LayoutFormItemsBinding
import com.akhil.finclutechtest.feature.money.data.FormData


//adapter for showing saved forms
class AdapterSavedForm (private var forms: List<FormData>
) : RecyclerView.Adapter<AdapterSavedForm.FormViewHolder>() {



    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FormViewHolder {
        val binding = LayoutFormItemsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FormViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FormViewHolder, position: Int) {
        holder.bind(forms[position])
    }

    override fun getItemCount(): Int = forms.size

    fun updateData(newForms: List<FormData>) {
        forms = newForms
        notifyDataSetChanged()
    }

    inner class FormViewHolder(private val binding: LayoutFormItemsBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(form: FormData) {
            binding.txtId.text = form.requestId
            binding.txtService.text = form.serviceName
            binding.txtAmount.text = form.amount.toString()
            binding.txtProvider.text = form.providerName

            binding.txtIdC.text = binding.root.context.getString(R.string.request_id)
            binding.txtServiceC.text = binding.root.context.getString(R.string.service_name)
            binding.txtProviderC.text = binding.root.context.getString(R.string.provider_name)
            binding.txtAmountC.text = binding.root.context.getString(R.string.amount_space)
            binding.btnView.text = binding.root.context.getString(R.string.view_request)

            binding.btnView.setOnClickListener{
                val bundle = Bundle().apply {
                    putString("json", form.jsonString)
                }

              it.findNavController().navigate(R.id.action_view_json,bundle)
            }
        }
    }
}