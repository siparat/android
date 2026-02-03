package ru.siparat.android.task4

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import ru.siparat.android.R

class Task4DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task4_detail)

        val user = intent.getSerializableExtra("USER_DATA") as? User

        user?.let {
            findViewById<ImageView>(R.id.detailAvatar).setImageResource(it.avatarResId)
            findViewById<TextView>(R.id.detailName).text = it.name
            findViewById<TextView>(R.id.detailAge).text = "Возраст: ${it.age}"
            findViewById<TextView>(R.id.detailEmail).text = it.email
        }
    }
}