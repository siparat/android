package ru.siparat.android.task3

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import ru.siparat.android.R

class Task3Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task3)

        val inputEditText: EditText = findViewById(R.id.inputEditText)
        val saveButton: Button = findViewById(R.id.saveButton)
        val viewButton: Button = findViewById(R.id.viewButton)
        val sharedPreferences: SharedPreferences = getSharedPreferences("Task3Prefs", Context.MODE_PRIVATE)

        saveButton.setOnClickListener {
            val text = inputEditText.text.toString()
            val editor = sharedPreferences.edit()
            editor.putString("SAVED_TEXT", text)
            editor.apply()
            Toast.makeText(this, "Данные сохранены!", Toast.LENGTH_SHORT).show()
        }

        viewButton.setOnClickListener {
            val intent = Intent(this, Task3DisplayActivity::class.java)
            startActivity(intent)
        }
    }
}