package ru.siparat.android.task4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import ru.siparat.android.R

class Task4AddActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task4_add)

        val nameInput: EditText = findViewById(R.id.addNameInput)
        val ageInput: EditText = findViewById(R.id.addAgeInput)
        val emailInput: EditText = findViewById(R.id.addEmailInput)
        val saveButton: Button = findViewById(R.id.saveUserButton)

        saveButton.setOnClickListener {
            val name = nameInput.text.toString()
            val ageStr = ageInput.text.toString()
            val email = emailInput.text.toString()

            if (name.isBlank() || ageStr.isBlank() || email.isBlank()) {
                Toast.makeText(this, "Пожалуйста, заполните все поля", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val age = ageStr.toIntOrNull()
            if (age == null) {
                Toast.makeText(this, "Некорректный возраст", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newUser = User(
                id = System.currentTimeMillis(),
                name = name,
                age = age,
                email = email,
                avatarResId = R.mipmap.ic_launcher
            )

            val resultIntent = Intent()
            resultIntent.putExtra("NEW_USER", newUser)
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}