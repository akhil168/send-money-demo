package com.akhil.finclutechtest.feature.money.presentation

import android.content.SharedPreferences
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.akhil.finclutechtest.feature.money.data.FormData
import com.akhil.finclutechtest.feature.money.presentation.redux.FormAction
import com.akhil.finclutechtest.feature.money.presentation.redux.FormState
import com.akhil.finclutechtest.feature.money.presentation.redux.FormStore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ViewModelForm @Inject constructor(
    private val store: FormStore,
    private val prefs: SharedPreferences,
    private val gson: Gson
) : ViewModel(){


    val formState: LiveData<FormState> = store.state



    //getting saved form data
    fun loadState() {
        val json = prefs.getString("form_state", null)
        if (json != null) {
            val restored = Gson().fromJson(json, FormState::class.java)
            store.dispatch(FormAction.SetState(restored))
        }
    }
}