package com.akhil.finclutechtest.feature.money.presentation.redux

import com.akhil.finclutechtest.feature.money.data.FormData


// action class for redux
sealed class FormAction {
    data class AddForm(val form: FormData) : FormAction()
    data class SetState(val state: FormState) : FormAction()
}