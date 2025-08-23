package com.akhil.finclutechtest.feature.money.presentation.redux

import com.akhil.finclutechtest.feature.money.data.FormData


//state for redux.
data class FormState(
    val forms: List<FormData> = emptyList()
)