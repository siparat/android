package ru.siparat.android.task2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import ru.siparat.android.R

class Task2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task2)

        val inputEditText: EditText = findViewById(R.id.inputEditText)
        val sendButton: Button = findViewById(R.id.sendButton)

        sendButton.setOnClickListener {
            val text = inputEditText.text.toString()
            val intent = Intent(this, Task2ResultActivity::class.java)
            intent.putExtra("EXTRA_TEXT", text)
            startActivity(intent)
        }
    }
}