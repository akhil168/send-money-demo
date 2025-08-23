package com.akhil.finclutechtest.feature.money.presentation.redux

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import javax.inject.Inject
import javax.inject.Singleton

//FormStore for redux. singleton class
@Singleton
class FormStore @Inject constructor() {
    private val _state = MutableLiveData(FormState())
    val state: LiveData<FormState> get() = _state

    fun dispatch(action: FormAction) {
        val newState = FormReducer.reduce(_state.value!!, action)
        _state.value = newState
    }
}