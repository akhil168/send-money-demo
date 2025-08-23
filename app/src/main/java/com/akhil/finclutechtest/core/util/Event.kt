package com.akhil.finclutechtest.core.util

// this class is used  as a wrapper for livedata. it will check if observer already received the data
open class Event<out T>(private val content: T) {

    private var hasBeenHandled = false

    fun getContentIfNotHandled(): T? {
        return if (hasBeenHandled) null
        else {
            hasBeenHandled = true
            content
        }
    }

    fun peekContent(): T = content
}