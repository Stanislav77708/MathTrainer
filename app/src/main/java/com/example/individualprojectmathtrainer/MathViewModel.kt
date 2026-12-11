package com.example.individualprojectmathtrainer

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class MathViewModel : ViewModel() {
    var totalCount = 0
    var correctCount = 0
    var level = 1
    private var streak = 0
    private var mistakes = 0

    var globalTotal = 0
    var globalCorrect = 0

    var useAdd = true
    var useSub = true
    var useMul = true
    var useDiv = true
    var gameMode = "sprint"

    val historyList = mutableListOf<String>()

    private val _question = MutableLiveData<String>()
    val question: LiveData<String> = _question

    private val _correctAnswer = MutableLiveData<Int>()
    val correctAnswer: LiveData<Int> = _correctAnswer

    fun generateQuestion() {
        var a = 0
        var b = 0
        var ans = 0
        var op = "+"

        val maxNumber = when (level) {
            1 -> 10
            2 -> 20
            3 -> 50
            else -> 100
        }

        // Собираем ТОЛЬКО те операции, которые выбрал пользователь
        val availableOps = mutableListOf<String>()
        if (useAdd) availableOps.add("+")
        if (useSub) availableOps.add("-")
        if (useMul) availableOps.add("*")
        if (useDiv) availableOps.add("/")

        // Если пользователь снял все галочки, принудительно даем сложение, чтобы не вылетело
        if (availableOps.isEmpty()) availableOps.add("+")

        op = availableOps.random()

        when (op) {
            "+" -> {
                a = Random.nextInt(1, maxNumber)
                b = Random.nextInt(1, maxNumber)
                ans = a + b
            }
            "-" -> {
                a = Random.nextInt(1, maxNumber)
                b = Random.nextInt(1, a)
                ans = a - b
            }
            "*" -> {
                a = Random.nextInt(1, if(level < 4) 10 else 20)
                b = Random.nextInt(1, if(level < 4) 10 else 20)
                ans = a * b
            }
            "/" -> {
                b = Random.nextInt(2, if(level < 4) 10 else 20)
                ans = Random.nextInt(2, 10)
                a = b * ans
            }
        }
        _question.value = "$a $op $b"
        _correctAnswer.value = ans
    }

    fun checkAnswer(userAnswer: Int): Boolean {
        totalCount++
        globalTotal++
        val isCorrect = userAnswer == _correctAnswer.value
        if (isCorrect) {
            correctCount++
            globalCorrect++
            streak++
            mistakes = 0
            if (streak >= 3 && level < 5) {
                level++
                streak = 0
            }
        } else {
            mistakes++
            streak = 0
            if (mistakes >= 2 && level > 1) {
                level--
                mistakes = 0
            }
        }
        generateQuestion()
        return isCorrect
    }

    fun resetSession() {
        totalCount = 0
        correctCount = 0
        streak = 0
        mistakes = 0
        level = 1
        generateQuestion()
    }
}