package ru.siparat.android.task1

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import ru.siparat.android.R

class Task1Activity : AppCompatActivity() {

    private lateinit var firstInput: EditText
    private lateinit var secondInput: EditText
    private lateinit var radioGroup: RadioGroup
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task1)

        firstInput = findViewById(R.id.firstInput)
        secondInput = findViewById(R.id.secondInput)
        radioGroup = findViewById(R.id.radioGroup)
        resultText = findViewById(R.id.result)

        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calculate()
            }
        }

        firstInput.addTextChangedListener(textWatcher)
        secondInput.addTextChangedListener(textWatcher)

        radioGroup.setOnCheckedChangeListener { _, _ ->
            calculate()
        }
        
        calculate()
    }

    private fun calculate() {
        val str1 = firstInput.text.toString()
        val str2 = secondInput.text.toString()

        if (str1.isEmpty() || str2.isEmpty()) {
            resultText.text = ""
            return
        }

        val num1 = str1.toDoubleOrNull()
        val num2 = str2.toDoubleOrNull()

        if (num1 == null || num2 == null) {
            resultText.text = "Ошибка"
            return
        }

        var res: Double? = 0.0

        when (radioGroup.checkedRadioButtonId) {
            R.id.radioPlus -> res = num1 + num2
            R.id.radioMinus -> res = num1 - num2
            R.id.radioMultiply -> res = num1 * num2
            R.id.radioDev -> {
                if (num2 == 0.0) {
                    res = null
                } else {
                    res = num1 / num2
                }
            }
        }

        if (res == null) {
            resultText.text = "Ошибка"
        } else {
            resultText.text = res.toString()
        }
    }
}