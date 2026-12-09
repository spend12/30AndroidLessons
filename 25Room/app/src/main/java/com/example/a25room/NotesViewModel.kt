package com.example.a25room

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class NotesViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getInstance(application).noteDao()

    private val query = MutableLiveData("")
    private val oldFirst = MutableLiveData(false)

    val notes: LiveData<List<Note>> = oldFirst.switchMap { asc ->
        query.switchMap { q ->
            val flow: Flow<List<Note>> = when {
                q.isBlank() && !asc -> dao.getAllDesc()
                q.isBlank() && asc  -> dao.getAllAsc()
                !asc               -> dao.searchDesc(q)
                else               -> dao.searchAsc(q)
            }
            flow.asLiveData()
        }
    }

    fun setQuery(q: String) {
        query.value = q.trim()
    }

    fun setOldFirst(old: Boolean) {
        oldFirst.value = old
    }

    fun add(text: String) {
        viewModelScope.launch {
            dao.insert(Note(text = text, createdAt = System.currentTimeMillis()))
        }
    }

    fun delete(note: Note) {
        viewModelScope.launch {
            dao.delete(note)
        }
    }
}