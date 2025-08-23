package com.akhil.finclutechtest.core.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel


//this view model is used to share configuration change across the fragments
class SharedViewModel :ViewModel() {

    private val _changeLang = MutableLiveData<String>()
    val changeLang: LiveData<String> get() = _changeLang

    fun changeLanguage(lan: String) {
        _changeLang.value = lan
    }
}