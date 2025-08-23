package com.akhil.finclutechtest

import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.ConfigurationCompat
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.akhil.finclutechtest.core.data.SharedViewModel
import com.akhil.finclutechtest.core.util.BaseActivity
import com.akhil.finclutechtest.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity() {
    lateinit var binding: ActivityMainBinding
    private val sharedViewModel: SharedViewModel by viewModels() // Activity scoped
    lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)

        navController = (supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment)
            .navController


        // need to hide history button for some fragments
        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.viewFormFragment, R.id.loginFragment, R.id.viewJson -> {
                    binding.btnForms.visibility = View.GONE
                }

                else -> {
                    binding.btnForms.visibility = View.VISIBLE
                }
            }
        }
        binding.toolbar.setupWithNavController(navController)
        checkLanguage()

        binding.btnToggleLang.setOnClickListener {
            changeLan()
        }

        binding.btnForms.setOnClickListener {
            gotoHistory()
        }
    }


    // when configuration change occurs, sharedViewModel will send data to fragments for configuration change
    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        val localeList = ConfigurationCompat.getLocales(newConfig)
        val selectedLocale = localeList.get(0)

        val languageCode = selectedLocale?.language
        sharedViewModel.changeLanguage(languageCode!!)


    }

    fun checkLanguage() {

        val lan = AppCompatDelegate.getApplicationLocales().toLanguageTags()

        when {
            lan == "ar" -> binding.btnToggleLang.text = "English"
            else -> binding.btnToggleLang.text = "عربي"
        }
    }


    fun changeLan() {
        val lan = AppCompatDelegate.getApplicationLocales().toLanguageTags()
        when {
            lan == "ar" -> switchLanguage("en")
            else -> switchLanguage("ar")
        }
        checkLanguage()
    }

    fun gotoHistory() {
        navController.navigate(R.id.viewFormFragment)
    }
}