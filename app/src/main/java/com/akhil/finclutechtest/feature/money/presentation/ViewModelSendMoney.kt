package com.akhil.finclutechtest.feature.money.presentation

import android.content.Context
import android.content.SharedPreferences
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.akhil.finclutechtest.feature.money.data.FormData
import com.akhil.finclutechtest.feature.money.presentation.redux.FormAction
import com.akhil.finclutechtest.feature.money.presentation.redux.FormState
import com.akhil.finclutechtest.feature.money.presentation.redux.FormStore
import com.example.example.SendMoneyResponse
import com.google.gson.Gson
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject


// view model class for send money fragment
@HiltViewModel
class ViewModelSendMoney @Inject constructor(
    private val store: FormStore,
    private val prefs: SharedPreferences,
    private val gson: Gson
) : ViewModel(

) {

    var dataToSave: MutableMap<String, Any> = mutableMapOf()

    private val _paymentInfo = MutableLiveData<SendMoneyResponse>()
    val paymentInfo: LiveData<SendMoneyResponse> = _paymentInfo

    val state: LiveData<FormState> = store.state

    fun addForm(form: FormData) {
        store.dispatch(FormAction.AddForm(form))
        saveState()
    }

    //saving forms after validation
    private fun saveState() {
        val json = Gson().toJson(state.value)
        prefs.edit().putString(
            "" + "form_state", json
        ).apply()
    }


    // function to load data from assets
    fun loadData(context: Context) {
        viewModelScope.launch {
            val jsonString = readJsonFromAssets(context, "data.json")
            val userList = Gson().fromJson(jsonString, SendMoneyResponse::class.java)
            _paymentInfo.value = userList
        }
    }

    // reading json data from assets
    private suspend fun readJsonFromAssets(context: Context, fileName: String): String =
        withContext(Dispatchers.IO) {
            context.assets.open(fileName)
                .bufferedReader()
                .use { it.readText() }
        }

}