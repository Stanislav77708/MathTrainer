package com.example.individualprojectmathtrainer

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment(R.layout.fragment_home) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<View>(R.id.btnPlay).setOnClickListener {
            findNavController().navigate(R.id.modeSelectFragment)
        }
        view.findViewById<View>(R.id.btnStats).setOnClickListener {
            findNavController().navigate(R.id.statsFragment)
        }
        view.findViewById<View>(R.id.btnSettings).setOnClickListener {
            findNavController().navigate(R.id.settingsFragment)
        }
        view.findViewById<View>(R.id.btnAbout).setOnClickListener {
            findNavController().navigate(R.id.aboutFragment)
        }
    }
}