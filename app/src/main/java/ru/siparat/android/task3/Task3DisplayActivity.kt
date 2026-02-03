package ru.siparat.android.task3

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import ru.siparat.android.R

class Task3DisplayActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task3_display)

        val displayTextView: TextView = findViewById(R.id.displayTextView)
        val sharedPreferences: SharedPreferences = getSharedPreferences("Task3Prefs", Context.MODE_PRIVATE)

        val savedText = sharedPreferences.getString("SAVED_TEXT", "Нет сохраненных данных")
        displayTextView.text = savedText
    }
}