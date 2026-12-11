package com.example.individualprojectmathtrainer

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController

class ResultFragment : Fragment(R.layout.fragment_result) {
    private val sharedViewModel: SharedViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvScore = view.findViewById<TextView>(R.id.tvFinalScore)
        tvScore.text = "Правильно: ${sharedViewModel.finalCorrect} из ${sharedViewModel.finalTotal}\nДостигнут уровень: ${sharedViewModel.finalLevel}"

        view.findViewById<View>(R.id.btnBackToMenu).setOnClickListener {
            findNavController().navigate(R.id.homeFragment)
        }
    }
}