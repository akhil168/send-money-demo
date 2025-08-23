package com.akhil.finclutechtest.core.util

import android.app.Activity
import android.content.Context
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.akhil.finclutechtest.core.data.SharedViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
open class BaseActivity: AppCompatActivity() {

    //switchLanguage is in BaseActivity.  so other activities who extend BaseActivity can use this function also
    fun switchLanguage( language: String) {
        val localeList = LocaleListCompat.forLanguageTags(language)
        AppCompatDelegate.setApplicationLocales(localeList)

    }
}