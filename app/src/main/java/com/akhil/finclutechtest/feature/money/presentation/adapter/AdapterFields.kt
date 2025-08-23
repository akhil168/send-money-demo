package com.akhil.finclutechtest.feature.money.presentation.adapter

import android.R
import android.text.InputFilter
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.RecyclerView
import com.akhil.finclutechtest.core.util.constants
import com.akhil.finclutechtest.databinding.LayoutEdittextItemBinding
import com.akhil.finclutechtest.databinding.LayoutSpinnerItemBinding
import com.example.example.Label
import com.example.example.RequiredFields
import com.google.gson.Gson
import org.json.JSONObject


// adapter for handling multiple form fields.
// viewholder will populate according to the view type

class AdapterFields(
    private val items:ArrayList<RequiredFields>,
)  : RecyclerView.Adapter<RecyclerView.ViewHolder>() {



    companion object {
        private const val TYPE_EDITTEXT = 1
        private const val TYPE_SPINNER = 2
    }

    // adapter will upadte using this function.
    fun updateData(newItems: List<RequiredFields>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int {

        return when (items.get(position).type) {
            constants.SPINNER -> TYPE_SPINNER
            constants.MSISIDN ,
            constants.TEXT ,
            constants.NUMBER -> TYPE_EDITTEXT
            else -> -1
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflator = LayoutInflater.from(parent.context)
        return  when(viewType)
        {
            TYPE_SPINNER -> {
                SpinnerViewolder(LayoutSpinnerItemBinding.inflate(inflator,parent,false))
            }
            TYPE_EDITTEXT ->
            {
                EditTextViewHolder(LayoutEdittextItemBinding.inflate(inflator,parent,false))

            }else ->
              EmptyViewHolder(View(parent.context))
        }
    }

    override fun getItemCount(): Int {
        return  items.size
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {

        val data = items[position]
        when (holder.itemViewType) {
            TYPE_SPINNER ->  (holder as SpinnerViewolder).bind(data)
            TYPE_EDITTEXT -> (holder as EditTextViewHolder).bind(data)

        }

    }



    //Edittext holder class
    inner  class  EditTextViewHolder(val editBinding:LayoutEdittextItemBinding)
        :RecyclerView.ViewHolder(editBinding.root)
    {
        fun bind(data: RequiredFields)
        {
            val currentLang = AppCompatDelegate.getApplicationLocales().toLanguageTags()

            editBinding.txtCaption.text = if(currentLang=="ar")data.label?.ar else data.label?.en
            editBinding.edtText.setText("")

            val hint = when {
                data.placeholder!!.isJsonObject -> {

                    val lbl=   Gson().fromJson(
                        data.validation_error_message,
                        Label::class.java
                    )
                    if(currentLang=="ar")lbl.ar else lbl.en
                }

                data.validation_error_message!!.isJsonPrimitive -> {
                    data.validation_error_message!!.asString
                }

                else -> ""
            }

            editBinding.edtText.hint = hint


            data.max_length?.let {
                if (it is Int) {
                    editBinding.edtText.filters = arrayOf(InputFilter.LengthFilter(it))
                }
            }


            data.validation?.let {
                editBinding.edtText.doAfterTextChanged { text ->

                      if(text!!.isNotEmpty()) {
                          val value = text.toString()

                          val isValid = if (!it.isEmpty()) it.toRegex().matches(value) else true
                          data.isValid = isValid

                          val msg = when {
                              data.validation_error_message!!.isJsonObject -> {


                                val lbl=   Gson().fromJson(
                                      data.validation_error_message,
                                      Label::class.java
                                  )
                                   if(currentLang=="ar")lbl.ar else lbl.en
                              }

                              data.validation_error_message!!.isJsonPrimitive -> {
                                  data.validation_error_message!!.asString
                              }

                              else -> ""
                          }
                          editBinding.edtText.error = if (!isValid) msg else null

                          if(isValid)
                          {
                              data.value = value
                          }

                      }else
                      {
                          data.isValid = false
                      }
                }
            }

            when(data.type){

                constants.MSISIDN ->
                {
                    editBinding.edtText.inputType = InputType.TYPE_CLASS_PHONE
                }
                constants.TEXT -> {
                    editBinding.edtText.inputType = InputType.TYPE_CLASS_TEXT

                }
                constants.NUMBER -> {
                    editBinding.edtText.inputType = InputType.TYPE_CLASS_NUMBER

                }
            }
        }
    }


    //spinner holder class
    inner class SpinnerViewolder(val spinnerBinding: LayoutSpinnerItemBinding) :
        RecyclerView.ViewHolder(spinnerBinding.root) {
        fun bind(data: RequiredFields) {

            val currentLang = AppCompatDelegate.getApplicationLocales().toLanguageTags()

            spinnerBinding.txtCaption.text = if(currentLang=="ar")data.label?.ar else data.label?.en


            val adapter = ArrayAdapter(
                spinnerBinding.root.context,
                R.layout.simple_spinner_dropdown_item,
                data.options.map { it.label ?: "" }
            )

            spinnerBinding.sprSpinner.setAdapter(adapter)

            spinnerBinding.sprSpinner.setOnItemClickListener { parent, view, position, id ->
                val selectedName = parent.getItemAtPosition(position).toString()
                val selectedItem = data.options.firstOrNull { it.label == selectedName }
                data.isValid =true
                data.value = selectedName
            }
        }
    }

    class EmptyViewHolder(view: View) : RecyclerView.ViewHolder(view)

}
