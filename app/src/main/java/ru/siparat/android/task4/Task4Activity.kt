package ru.siparat.android.task4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ru.siparat.android.R

class Task4Activity : AppCompatActivity() {

    private lateinit var adapter: UserAdapter
    private val users = mutableListOf<User>()
    private var filteredUsers = listOf<User>()

    private val addUserLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val newUser = result.data?.getSerializableExtra("NEW_USER") as? User
            newUser?.let {
                users.add(it)
                filter(findViewById<EditText>(R.id.searchEditText).text.toString())
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task4)

        if (users.isEmpty()) {
            users.add(User(1, "Иван Иванов", 25, "ivan@example.com", R.mipmap.ic_launcher))
            users.add(User(2, "Петр Петров", 30, "petr@example.com", R.mipmap.ic_launcher))
            users.add(User(3, "Мария Сидорова", 22, "maria@example.com", R.mipmap.ic_launcher))
        }
        filteredUsers = users.toList()

        val recyclerView: RecyclerView = findViewById(R.id.usersRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = UserAdapter(filteredUsers) { user ->
            val intent = Intent(this, Task4DetailActivity::class.java)
            intent.putExtra("USER_DATA", user)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        val searchEditText: EditText = findViewById(R.id.searchEditText)
        searchEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                filter(s.toString())
            }
        })

        val addUserButton: Button = findViewById(R.id.addUserButton)
        addUserButton.setOnClickListener {
            val intent = Intent(this, Task4AddActivity::class.java)
            addUserLauncher.launch(intent)
        }
    }

    private fun filter(query: String) {
        filteredUsers = if (query.isEmpty()) {
            users.toList()
        } else {
            users.filter { it.name.contains(query, ignoreCase = true) }
        }
        adapter.updateList(filteredUsers)
    }
}