package com.akhil.finclutechtest.core.util

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


//singleton  SharedPrefs class
@Module
@InstallIn(SingletonComponent::class)
  object PrefsHelper {
    @Provides
    @Singleton
    fun provideSharedPrefs( @ApplicationContext context: Context): SharedPreferences =
        context.getSharedPreferences("form_prefs", Context.MODE_PRIVATE)

    @Provides
    @Singleton
    fun provideGson(): Gson = Gson()
}
