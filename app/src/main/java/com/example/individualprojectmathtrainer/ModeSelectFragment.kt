package com.example.individualprojectmathtrainer

import android.os.Bundle
import android.view.View
import android.widget.CheckBox
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController

class ModeSelectFragment : Fragment(R.layout.fragment_mode_select) {
    private val viewModel: MathViewModel by activityViewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val cbAdd = view.findViewById<CheckBox>(R.id.cbAdd)
        val cbSub = view.findViewById<CheckBox>(R.id.cbSub)
        val cbMul = view.findViewById<CheckBox>(R.id.cbMul)
        val cbDiv = view.findViewById<CheckBox>(R.id.cbDiv)

        fun saveSettings() {
            viewModel.useAdd = cbAdd.isChecked
            viewModel.useSub = cbSub.isChecked
            viewModel.useMul = cbMul.isChecked
            viewModel.useDiv = cbDiv.isChecked
        }

        view.findViewById<View>(R.id.btnModeSprint).setOnClickListener {
            saveSettings()
            viewModel.gameMode = "sprint"
            findNavController().navigate(R.id.trainingFragment)
        }

        view.findViewById<View>(R.id.btnModeNoError).setOnClickListener {
            saveSettings()
            viewModel.gameMode = "no_error"
            findNavController().navigate(R.id.trainingFragment)
        }

        view.findViewById<View>(R.id.btnModeFree).setOnClickListener {
            saveSettings()
            viewModel.gameMode = "free"
            findNavController().navigate(R.id.trainingFragment)
        }

        view.findViewById<View>(R.id.btnBackFromMode).setOnClickListener {
            findNavController().navigate(R.id.homeFragment)
        }
    }
}