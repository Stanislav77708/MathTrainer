package com.example.individualprojectmathtrainer

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.Bundle
import android.os.CountDownTimer
import android.os.VibrationEffect
import android.os.Vibrator
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController

class TrainingFragment : Fragment(R.layout.fragment_training) {
    private val viewModel: MathViewModel by activityViewModels()
    private val sharedViewModel: SharedViewModel by activityViewModels()
    private var timer: CountDownTimer? = null

    private lateinit var toneGenerator: ToneGenerator
    private lateinit var vibrator: Vibrator
    private lateinit var prefs: android.content.SharedPreferences

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.resetSession()

        // Инициализация звука и вибрации
        toneGenerator = ToneGenerator(AudioManager.STREAM_MUSIC, 100)
        vibrator = requireContext().getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        prefs = requireContext().getSharedPreferences("settings", Context.MODE_PRIVATE)

        val tvQuestion = view.findViewById<TextView>(R.id.tvQuestion)
        val tvLevel = view.findViewById<TextView>(R.id.tvLevel)
        val tvTimer = view.findViewById<TextView>(R.id.tvTimer)
        val etAnswer = view.findViewById<EditText>(R.id.etAnswer)
        val tvFeedback = view.findViewById<TextView>(R.id.tvFeedback)
        val btnFinish = view.findViewById<Button>(R.id.btnFinish)
        val btnQuit = view.findViewById<Button>(R.id.btnQuit)

        viewModel.question.observe(viewLifecycleOwner) { q ->
            tvQuestion.text = "$q ="
            etAnswer.text.clear()
        }

        viewModel.correctAnswer.observe(viewLifecycleOwner) {
            tvLevel.text = "Уровень: ${viewModel.level}"
        }

        if (viewModel.gameMode == "sprint") {
            btnFinish.visibility = View.GONE
            tvTimer.visibility = View.VISIBLE
            startTimer(tvTimer)
        } else if (viewModel.gameMode == "no_error") {
            btnFinish.visibility = View.GONE
            tvTimer.visibility = View.GONE
        } else {
            btnFinish.visibility = View.VISIBLE
            tvTimer.visibility = View.GONE
        }

        view.findViewById<Button>(R.id.btnSubmit).setOnClickListener {
            val userAnswerStr = etAnswer.text.toString()
            if (userAnswerStr.isNotEmpty()) {
                val isCorrect = viewModel.checkAnswer(userAnswerStr.toInt())
                if (isCorrect) {
                    tvFeedback.text = "Верно!"
                    tvFeedback.setTextColor(android.graphics.Color.GREEN)
                    playSoundAndVibrate(isCorrect = true)
                } else {
                    tvFeedback.text = "Ошибка!"
                    tvFeedback.setTextColor(android.graphics.Color.RED)
                    playSoundAndVibrate(isCorrect = false)

                    if (viewModel.gameMode == "no_error") {
                        Toast.makeText(context, "Режим без ошибок завершен", Toast.LENGTH_SHORT).show()
                        finishGame()
                    }
                }
            } else {
                Toast.makeText(context, "Введите ответ", Toast.LENGTH_SHORT).show()
            }
        }

        btnFinish.setOnClickListener { finishGame() }
        btnQuit.setOnClickListener { finishGame() }
    }

    private fun playSoundAndVibrate(isCorrect: Boolean) {
        // Звук
        if (prefs.getBoolean("sound", true)) {
            if (isCorrect) {
                toneGenerator.startTone(ToneGenerator.TONE_PROP_BEEP, 150)
            } else {
                toneGenerator.startTone(ToneGenerator.TONE_SUP_ERROR, 200)
            }
        }

        // Вибрация
        if (prefs.getBoolean("vibration", true)) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val effect = if (isCorrect) {
                    VibrationEffect.createOneShot(50, VibrationEffect.DEFAULT_AMPLITUDE)
                } else {
                    VibrationEffect.createWaveform(longArrayOf(0, 100, 50, 100), -1)
                }
                vibrator.vibrate(effect)
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(if (isCorrect) 50 else 200)
            }
        }
    }

    private fun startTimer(tvTimer: TextView) {
        timer = object : CountDownTimer(60000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                tvTimer.text = "${millisUntilFinished / 1000} сек"
            }

            override fun onFinish() {
                tvTimer.text = "0 сек"
                finishGame()
            }
        }.start()
    }

    private fun finishGame() {
        timer?.cancel()
        sharedViewModel.finalCorrect = viewModel.correctCount
        sharedViewModel.finalTotal = viewModel.totalCount
        sharedViewModel.finalLevel = viewModel.level

        val modeName = when(viewModel.gameMode) {
            "sprint" -> "Спринт"
            "no_error" -> "Без ошибок"
            else -> "Свободная"
        }
        viewModel.historyList.add("$modeName: ${viewModel.correctCount} из ${viewModel.totalCount}")

        findNavController().navigate(R.id.resultFragment)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        timer?.cancel()
        toneGenerator.release() // Освобождаем ресурсы звука
    }
}