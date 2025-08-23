package com.akhil.finclutechtest.core.util

import android.app.Activity
import android.app.ProgressDialog
import android.content.Context
import android.graphics.Color
import android.view.View
import androidx.fragment.app.Fragment
import com.google.android.material.snackbar.Snackbar

object  Util {

    private var progressDialog: ProgressDialog? = null

     fun showLoader(context:Context) {
        if (progressDialog == null) {
            progressDialog = ProgressDialog(context).apply {
                setMessage("Loading...")
                setCancelable(false)
            }
        }
        progressDialog?.show()
    }

     fun hideLoader() {
        progressDialog?.dismiss()
    }

    fun generateRandomCode(length: Int = 5): String {
        val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
        return (1..length)
            .map { chars.random() }
            .joinToString("").lowercase()
    }

}


//extension function on view . for easily showing snackbar
fun View.showError(message: String, duration: Int = Snackbar.LENGTH_SHORT) {
    Snackbar.make(this, message, duration).apply {
        setBackgroundTint(Color.parseColor("#D32F2F"))
        setTextColor(Color.WHITE)
        show()
    }
}

fun View.showSuccess(message: String, duration: Int = Snackbar.LENGTH_SHORT) {
    Snackbar.make(this, message, duration).apply {
        setBackgroundTint(Color.parseColor("#388E3C"))
        setTextColor(Color.WHITE)
        show()
    }
}
