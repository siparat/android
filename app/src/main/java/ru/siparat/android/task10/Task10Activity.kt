package ru.siparat.android.task10

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.SystemClock
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import ru.siparat.android.R

class Task10Activity : AppCompatActivity() {

    private lateinit var tvTimer: TextView
    private lateinit var btnStartPause: Button
    private lateinit var btnReset: Button
    private lateinit var btnLap: Button
    private lateinit var tvLaps: TextView

    private val handler = Handler(Looper.getMainLooper())
    private var startTime = 0L
    private var timeInMilliseconds = 0L
    private var timeSwapBuff = 0L
    private var updateTime = 0L
    private var isRunning = false

    private val lapTimes = StringBuilder()
    private var lapCount = 1

    private val updateTimerThread: Runnable = object : Runnable {
        override fun run() {
            timeInMilliseconds = SystemClock.uptimeMillis() - startTime
            updateTime = timeSwapBuff + timeInMilliseconds

            val secs = (updateTime / 1000).toInt()
            val mins = secs / 60
            val milliseconds = (updateTime % 1000).toInt()

            tvTimer.text = String.format("%02d:%02d:%03d", mins, secs % 60, milliseconds)
            handler.postDelayed(this, 10)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task10)

        tvTimer = findViewById(R.id.tvTimer)
        btnStartPause = findViewById(R.id.btnStartPause)
        btnReset = findViewById(R.id.btnReset)
        btnLap = findViewById(R.id.btnLap)
        tvLaps = findViewById(R.id.tvLaps)

        btnStartPause.setOnClickListener {
            if (isRunning) {
                pauseTimer()
            } else {
                startTimer()
            }
        }

        btnReset.setOnClickListener {
            resetTimer()
        }

        btnLap.setOnClickListener {
            recordLap()
        }
    }

    private fun startTimer() {
        startTime = SystemClock.uptimeMillis()
        handler.postDelayed(updateTimerThread, 0)
        isRunning = true
        btnStartPause.text = "Пауза"
        btnLap.isEnabled = true
        btnReset.isEnabled = false
    }

    private fun pauseTimer() {
        timeSwapBuff += timeInMilliseconds
        handler.removeCallbacks(updateTimerThread)
        isRunning = false
        btnStartPause.text = "Старт"
        btnLap.isEnabled = false
        btnReset.isEnabled = true
    }

    private fun resetTimer() {
        timeSwapBuff = 0L
        timeInMilliseconds = 0L
        updateTime = 0L
        startTime = 0L
        tvTimer.text = "00:00:000"
        
        lapTimes.clear()
        tvLaps.text = ""
        lapCount = 1
        
        btnStartPause.text = "Старт"
        btnLap.isEnabled = false
    }

    private fun recordLap() {
        val currentTimerText = tvTimer.text.toString()
        lapTimes.insert(0, "Круг $lapCount: $currentTimerText\n")
        tvLaps.text = lapTimes.toString()
        lapCount++
    }
}
