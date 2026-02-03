package ru.siparat.android.task8

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import android.widget.AdapterView
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import ru.siparat.android.R

class Task8Activity : AppCompatActivity() {

    private val viewModel: BookViewModel by viewModels()
    private lateinit var adapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task8)

        setupRecyclerView()
        setupFab()
        setupFilter()

        viewModel.books.observe(this) { books ->
            adapter.submitList(books)
        }
    }

    private fun setupRecyclerView() {
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewBooks)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = BookAdapter(
            onItemClick = { book -> showEditBookDialog(book) },
            onCheckChanged = { book, isChecked ->
                val updatedBook = book.copy(isRead = isChecked)
                viewModel.update(updatedBook)
            }
        )
        recyclerView.adapter = adapter
    }

    private fun setupFab() {
        findViewById<FloatingActionButton>(R.id.fabAddBook).setOnClickListener {
            showAddBookDialog()
        }
    }

    private fun setupFilter() {
        val spinner = findViewById<Spinner>(R.id.spinnerFilter)
        val filters = arrayOf("Все", "Прочитано", "Не прочитано")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, filters)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val filter = when (position) {
                    1 -> true
                    2 -> false
                    else -> null
                }
                viewModel.setFilter(filter)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun showAddBookDialog() {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_task, null)
        val titleInput = dialogView.findViewById<EditText>(R.id.editTextTitle)
        val authorInput = dialogView.findViewById<EditText>(R.id.editTextAuthor)

        AlertDialog.Builder(this)
            .setTitle("Новая книга")
            .setView(dialogView)
            .setPositiveButton("Добавить") { _, _ ->
                val title = titleInput.text.toString()
                val author = authorInput.text.toString()

                if (title.isNotEmpty() && author.isNotEmpty()) {
                    val newBook = Book(
                        title = title,
                        author = author,
                        isRead = false
                    )
                    viewModel.insert(newBook)
                } else {
                    Toast.makeText(this, "Введите название и автора", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun showEditBookDialog(book: Book) {
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add_task, null)
        val titleInput = dialogView.findViewById<EditText>(R.id.editTextTitle)
        val authorInput = dialogView.findViewById<EditText>(R.id.editTextAuthor)

        titleInput.setText(book.title)
        authorInput.setText(book.author)

        AlertDialog.Builder(this)
            .setTitle("Редактировать книгу")
            .setView(dialogView)
            .setPositiveButton("Сохранить") { _, _ ->
                val title = titleInput.text.toString()
                val author = authorInput.text.toString()

                if (title.isNotEmpty() && author.isNotEmpty()) {
                    val updatedBook = book.copy(
                        title = title,
                        author = author
                    )
                    viewModel.update(updatedBook)
                }
            }
            .setNeutralButton("Удалить") { _, _ ->
                viewModel.delete(book)
            }
            .setNegativeButton("Отмена", null)
            .show()
    }
}
