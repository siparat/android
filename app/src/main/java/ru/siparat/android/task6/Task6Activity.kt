package ru.siparat.android.task6

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import ru.siparat.android.R

class Task6Activity : AppCompatActivity() {

    private lateinit var adapter: ShoppingAdapter
    private val shoppingList = mutableListOf<String>()
    private val prefsName = "ShoppingPrefs"
    private val keyList = "SHOPPING_LIST"
    private val separator = ";;;"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task6)

        loadList()

        val recyclerView: RecyclerView = findViewById(R.id.shoppingRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = ShoppingAdapter(shoppingList, 
            onEdit = { position, item -> showEditDialog(position, item) },
            onDelete = { position -> deleteItem(position) }
        )
        recyclerView.adapter = adapter

        val addButton: Button = findViewById(R.id.addItemButton)
        addButton.setOnClickListener {
            showAddDialog()
        }
    }

    private fun showAddDialog() {
        val input = EditText(this)
        input.hint = "Название товара"
        AlertDialog.Builder(this)
            .setTitle("Добавить")
            .setView(input)
            .setPositiveButton("ОК") { _, _ ->
                val text = input.text.toString()
                if (text.isNotBlank()) {
                    addItem(text)
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun showEditDialog(position: Int, currentText: String) {
        val input = EditText(this)
        input.setText(currentText)
        AlertDialog.Builder(this)
            .setTitle("Редактировать")
            .setView(input)
            .setPositiveButton("ОК") { _, _ ->
                val text = input.text.toString()
                if (text.isNotBlank()) {
                    updateItem(position, text)
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun addItem(item: String) {
        shoppingList.add(item)
        adapter.notifyItemInserted(shoppingList.size - 1)
        saveList()
    }

    private fun updateItem(position: Int, newItem: String) {
        shoppingList[position] = newItem
        adapter.notifyItemChanged(position)
        saveList()
    }

    private fun deleteItem(position: Int) {
        shoppingList.removeAt(position)
        adapter.notifyItemRemoved(position)
        saveList()
    }

    private fun saveList() {
        val prefs = getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        val data = shoppingList.joinToString(separator)
        prefs.edit().putString(keyList, data).apply()
    }

    private fun loadList() {
        val prefs = getSharedPreferences(prefsName, Context.MODE_PRIVATE)
        val data = prefs.getString(keyList, "") ?: ""
        if (data.isNotEmpty()) {
            shoppingList.clear()
            shoppingList.addAll(data.split(separator))
        }
    }
}