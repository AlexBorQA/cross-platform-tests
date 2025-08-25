package com.example.timerapp

import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var timerTextView: TextView
    private lateinit var inputEditText: EditText
    private lateinit var startButton: Button
    private lateinit var stopButton: Button
    private lateinit var resetButton: Button
    private var countDownTimer: CountDownTimer? = null
    private var isTimerRunning = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        timerTextView = findViewById(R.id.timerTextView)
        inputEditText = findViewById(R.id.inputEditText)
        startButton = findViewById(R.id.startButton)
        stopButton = findViewById(R.id.stopButton)
        resetButton = findViewById(R.id.resetButton)

        setupButtons()
    }

    private fun setupButtons() {
        startButton.setOnClickListener {
            startTimer()
        }

        stopButton.setOnClickListener {
            stopTimer()
        }

        resetButton.setOnClickListener {
            resetTimer()
        }
    }

    private fun startTimer() {
        val input = inputEditText.text.toString()
        if (input.isNotEmpty() && !isTimerRunning) {
            val seconds = input.toLong() * 1000
            countDownTimer = object : CountDownTimer(seconds, 1000) {
                override fun onTick(millisUntilFinished: Long) {
                    val secondsLeft = millisUntilFinished / 1000
                    val minutes = secondsLeft / 60
                    val secs = secondsLeft % 60
                    timerTextView.text = String.format("%02d:%02d", minutes, secs)
                }

                override fun onFinish() {
                    timerTextView.text = "00:00"
                    isTimerRunning = false
                    updateButtonStates()
                }
            }.start()
            isTimerRunning = true
            updateButtonStates()
        }
    }

    private fun stopTimer() {
        countDownTimer?.cancel()
        isTimerRunning = false
        updateButtonStates()
    }

    private fun resetTimer() {
        countDownTimer?.cancel()
        timerTextView.text = "00:00"
        inputEditText.text.clear()
        isTimerRunning = false
        updateButtonStates()
    }

    private fun updateButtonStates() {
        startButton.isEnabled = !isTimerRunning
        stopButton.isEnabled = isTimerRunning
    }
}
