package com.example.example


data class RequiredFields (

 var label : Label?  = Label(),
 var name : String? = null,
 var placeholder: String? = null,
 var type : String? = null,
 var validation : String? = null,
 var maxLength: Int?    = null,
 var validationErrorMessage : String? = null

)