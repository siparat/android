package ru.siparat.android.task2

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import ru.siparat.android.R

class Task2ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task2_result)

        val receivedText = intent.getStringExtra("EXTRA_TEXT") ?: ""
        
        val receivedTextView: TextView = findViewById(R.id.receivedTextView)
        val charCountTextView: TextView = findViewById(R.id.charCountTextView)

        receivedTextView.text = receivedText
        charCountTextView.text = "Количество символов: ${receivedText.length}"
    }
}