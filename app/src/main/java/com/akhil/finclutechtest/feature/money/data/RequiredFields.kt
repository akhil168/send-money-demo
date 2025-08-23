package com.example.example

import com.google.gson.JsonElement


data class RequiredFields (

 var label : Label?  = Label(),
 var name : String? = null,
 var placeholder: JsonElement? = null,
 var type : String? = null,
 var validation : String? = null,
 var max_length: Any?    = null,
 var isValid : Boolean = false,
 var isFocused:Boolean = false,
 var value:Any? ,

 var validation_error_message : JsonElement? = null,

 var options : ArrayList<Option> = arrayListOf()


)