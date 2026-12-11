package com.example.individualprojectmathtrainer

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController

class HistoryFragment : Fragment(R.layout.fragment_history) {
    private val viewModel: MathViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val container = view.findViewById<LinearLayout>(R.id.historyContainer)

        if (viewModel.historyList.isEmpty()) {
            val tv = TextView(context)
            tv.text = "Пока нет тренировок"
            tv.textSize = 18f
            container.addView(tv)
        } else {
            for (item in viewModel.historyList) {
                val tv = TextView(context)
                tv.text = item
                tv.textSize = 18f
                tv.setPadding(0, 16, 0, 16)
                container.addView(tv)
            }
        }

        view.findViewById<View>(R.id.btnBackFromHistory).setOnClickListener {
            findNavController().navigate(R.id.statsFragment)
        }
    }
}