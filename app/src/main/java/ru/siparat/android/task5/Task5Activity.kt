package ru.siparat.android.task5

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import ru.siparat.android.R

class Task5Activity : AppCompatActivity() {

    private lateinit var colorDisplayView: TextView
    private val prefsName = "Task5Prefs"
    private val keyColor = "SELECTED_COLOR"
    private val keyColorName = "SELECTED_COLOR_NAME"

    private val colorsMap = mapOf(
        "Красный" to Color.RED,
        "Зеленый" to Color.GREEN,
        "Синий" to Color.BLUE,
        "Желтый" to Color.YELLOW,
        "Голубой" to Color.CYAN,
        "Маджента" to Color.MAGENTA
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task5)

        colorDisplayView = findViewById(R.id.colorDisplayView)
        val selectButton: Button = findViewById(R.id.selectColorButton)
        val resetButton: Button = findViewById(R.id.resetButton)

        loadColor()

        selectButton.setOnClickListener {
            showColorDialog()
        }

        resetButton.setOnClickListener {
            resetColor()
        }
    }

    private fun showColorDialog() {
        val colorNames = colorsMap.keys.toTypedArray()

        val builder = AlertDialog.Builder(this)
        builder.setTitle("Выберите цвет")
        builder.setItems(colorNames) { _, which ->
            val selectedName = colorNames[which]
            val selectedColor = colorsMap[selectedName]

            if (selectedColor != null) {
                updateUI(selectedName, selectedColor)
                saveColor(selectedName, selectedColor)
            } else {
                Toast.makeText(this, "Ошибка выбора цвета", Toast.LENGTH_SHORT).show()
            }
        }
        builder.show()
    }

    private fun updateUI(name: String, color: Int) {
        colorDisplayView.setBackgroundColor(color)
        colorDisplayView.text = "Выбран: $name"
        
        if (name == "Желтый" || name == "Голубой" || name == "Зеленый") {
             colorDisplayView.setTextColor(Color.BLACK)
        } else {
             colorDisplayView.setTextColor(Color.WHITE)
        }
    }

    private fun saveColor(name: String, color: Int) {
        val prefs = getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        prefs.edit().apply {
            putString(keyColorName, name)
            putInt(keyColor, color)
            apply()
        }
    }

    private fun loadColor() {
        val prefs = getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        if (prefs.contains(keyColor)) {
            val name = prefs.getString(keyColorName, "Неизвестный") ?: "Неизвестный"
            val color = prefs.getInt(keyColor, Color.LTGRAY)
            updateUI(name, color)
        } else {
            resetUI()
        }
    }

    private fun resetColor() {
        val prefs = getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        prefs.edit().clear().apply()
        resetUI()
        Toast.makeText(this, "Цвет сброшен", Toast.LENGTH_SHORT).show()
    }

    private fun resetUI() {
        colorDisplayView.setBackgroundColor(Color.parseColor("#E0E0E0"))
        colorDisplayView.text = "Цвет не выбран"
        colorDisplayView.setTextColor(Color.BLACK)
    }
}