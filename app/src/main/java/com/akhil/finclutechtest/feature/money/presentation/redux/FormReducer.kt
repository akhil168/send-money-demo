package com.akhil.finclutechtest.feature.money.presentation.redux


// reducer for redux
object FormReducer {
    fun reduce(state: FormState, action: FormAction): FormState {
        return when (action) {
            is FormAction.AddForm -> state.copy(forms = state.forms + action.form)
            is FormAction.SetState -> action.state
        }
    }
}