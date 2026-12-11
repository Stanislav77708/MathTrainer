package com.example.individualprojectmathtrainer

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController

class StatsFragment : Fragment(R.layout.fragment_stats) {
    private val viewModel: MathViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tvStats = view.findViewById<TextView>(R.id.tvGlobalStats)
        tvStats.text = "Всего решено: ${viewModel.globalTotal}\nПравильных: ${viewModel.globalCorrect}"

        view.findViewById<View>(R.id.btnHistory).setOnClickListener {
            findNavController().navigate(R.id.historyFragment)
        }
        view.findViewById<View>(R.id.btnBackFromStats).setOnClickListener {
            findNavController().navigate(R.id.homeFragment)
        }
    }
}