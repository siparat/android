package ru.siparat.android.task8

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import ru.siparat.android.R

class BookAdapter(
    private val onItemClick: (Book) -> Unit,
    private val onCheckChanged: (Book, Boolean) -> Unit
) : ListAdapter<Book, BookAdapter.BookViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_task, parent, false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.textViewTitle)
        private val author: TextView = itemView.findViewById(R.id.textViewAuthor)
        private val checkBox: CheckBox = itemView.findViewById(R.id.checkBoxRead)

        fun bind(book: Book) {
            title.text = book.title
            author.text = book.author

            checkBox.setOnCheckedChangeListener(null)
            checkBox.isChecked = book.isRead

            checkBox.setOnCheckedChangeListener { _, isChecked ->
                onCheckChanged(book, isChecked)
            }

            itemView.setOnClickListener {
                onItemClick(book)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Book>() {
        override fun areItemsTheSame(oldItem: Book, newItem: Book): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Book, newItem: Book): Boolean {
            return oldItem == newItem
        }
    }
}
