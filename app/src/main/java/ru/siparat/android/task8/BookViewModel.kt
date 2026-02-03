package ru.siparat.android.task8

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class BookViewModel(application: Application) : AndroidViewModel(application) {

    private val dao: BookDao = AppDatabase.getDatabase(application).bookDao()
    
    private val _filterStatus = MutableLiveData<Boolean?>(null)

    val books: LiveData<List<Book>> = _filterStatus.switchMap { status ->
        if (status == null) {
            dao.getAllBooksSortedByAuthor()
        } else {
            dao.getBooksByStatus(status)
        }
    }

    fun setFilter(status: Boolean?) {
        _filterStatus.value = status
    }

    fun insert(book: Book) = viewModelScope.launch {
        dao.insert(book)
    }

    fun update(book: Book) = viewModelScope.launch {
        dao.update(book)
    }

    fun delete(book: Book) = viewModelScope.launch {
        dao.delete(book)
    }
}
