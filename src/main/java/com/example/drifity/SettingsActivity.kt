package com.example.drifity

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.Switch
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.drifity.R

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // --- Language Spinner ---
        val spinner = findViewById<Spinner>(R.id.languageSpinner)
        val languages = arrayOf("English", "isiZulu", "Afrikaans")
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, languages)

        // --- Dark Mode Switch ---
        val switchDarkMode = findViewById<Switch>(R.id.switchDarkMode)
        val sharedPref = getSharedPreferences("AppSettings", Context.MODE_PRIVATE)

        // Restore theme
        val isDarkMode = sharedPref.getBoolean("DarkMode", false)
        switchDarkMode.isChecked = isDarkMode
        applyTheme(isDarkMode)

        // Listen for toggle change
        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            applyTheme(isChecked)
            sharedPref.edit().putBoolean("DarkMode", isChecked).apply()
        }
    }

    private fun applyTheme(darkMode: Boolean) {
        if (darkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }
}
