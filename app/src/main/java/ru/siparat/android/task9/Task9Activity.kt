package ru.siparat.android.task9

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import ru.siparat.android.R

class Task9Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task9)

        findViewById<Button>(R.id.btnOpenDetail).setOnClickListener {
            val intent = Intent(this, Task9DetailActivity::class.java)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_up, R.anim.stay)
        }
    }
}