package com.akhil.finclutechtest.feature.money.data

data class FormData(
    val requestId: String,
    val serviceName: String,
    val providerName: String,
    val amount: Any,
    val jsonString: String,
)
