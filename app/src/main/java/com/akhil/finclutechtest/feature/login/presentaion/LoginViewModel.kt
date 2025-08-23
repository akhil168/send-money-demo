package com.akhil.finclutechtest.feature.login.presentaion

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.akhil.finclutechtest.core.util.Event
import com.akhil.finclutechtest.feature.login.data.LoginRepository
import com.akhil.finclutechtest.feature.login.data.LoginResponse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(val repository: LoginRepository) : ViewModel() {

     val _loginResult = MutableLiveData<Event<LoginResponse>>()
      val loginResult: LiveData<Event<LoginResponse>> get() = _loginResult


    //login function
    fun doLogin(username: String, password: String) {
        viewModelScope.launch {
            val result = repository.login(username, password)
            _loginResult.value = Event(result)
        }
    }
}