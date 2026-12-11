package com.example.individualprojectmathtrainer

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Switch
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController

class SettingsFragment : Fragment(R.layout.fragment_settings) {
    private val viewModel: MathViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val switchDarkTheme = view.findViewById<Switch>(R.id.switchDarkTheme)
        val switchSound = view.findViewById<Switch>(R.id.switchSound)
        val switchVibration = view.findViewById<Switch>(R.id.switchVibration)

        val prefs = requireContext().getSharedPreferences("settings", Context.MODE_PRIVATE)

        // Загружаем сохраненные настройки
        switchDarkTheme.isChecked = prefs.getBoolean("dark_theme", false)
        switchSound.isChecked = prefs.getBoolean("sound", true)
        switchVibration.isChecked = prefs.getBoolean("vibration", true)

        switchDarkTheme.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("dark_theme", isChecked).apply()
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        switchSound.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("sound", isChecked).apply()
        }

        switchVibration.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("vibration", isChecked).apply()
        }

        view.findViewById<View>(R.id.btnReset).setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Сброс")
                .setMessage("Вы уверены, что хотите удалить всю статистику?")
                .setPositiveButton("Да") { _, _ ->
                    viewModel.globalTotal = 0
                    viewModel.globalCorrect = 0
                    viewModel.historyList.clear()
                }
                .setNegativeButton("Отмена", null)
                .show()
        }
        view.findViewById<View>(R.id.btnBackFromSettings).setOnClickListener {
            findNavController().navigate(R.id.homeFragment)
        }
    }
}