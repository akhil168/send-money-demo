package com.akhil.finclutechtest.feature.login.data

import kotlinx.coroutines.delay
import javax.inject.Inject

class LoginRepository @Inject constructor() {


    //login function which mimics 2 second delay
    suspend fun login(username: String, password: String): LoginResponse {
        delay(2000)
        return if (username.isNotEmpty() && password.isNotEmpty()) {
            LoginResponse(true, "Login Successful!")
        } else {
            LoginResponse(false, "Invalid credentials")
        }
    }
}