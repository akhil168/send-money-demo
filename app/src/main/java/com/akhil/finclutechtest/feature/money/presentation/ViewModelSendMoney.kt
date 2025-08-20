package com.akhil.finclutechtest.feature.money.presentation

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.example.SendMoneyResponse
import com.google.gson.Gson
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class ViewModelSendMoney@Inject constructor() :ViewModel(){

    private val _users = MutableLiveData<SendMoneyResponse>()
    val users: LiveData<SendMoneyResponse> = _users

    fun loadData(context: Context) {
        viewModelScope.launch {
            val jsonString = readJsonFromAssets(context, "data.json")
            val userList = Gson().fromJson(jsonString, SendMoneyResponse::class.java)
            _users.value = userList
        }
    }

    private suspend fun readJsonFromAssets(context: Context, fileName: String): String =
        withContext(Dispatchers.IO) {
            context.assets.open(fileName)
                .bufferedReader()
                .use { it.readText() }
        }

}