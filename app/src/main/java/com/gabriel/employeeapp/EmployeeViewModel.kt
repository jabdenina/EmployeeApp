package com.gabriel.employeeapp

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gabriel.employeeapp.data.model.Person
import com.gabriel.employeeapp.data.remote.PersonApi
import com.gabriel.employeeapp.data.repository.PersonRepository
import com.gabriel.employeeapp.di.RetrofitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PersonViewModel(application: Application): AndroidViewModel(application) {
    private val _people = MutableStateFlow<List<Person>>(emptyList())
    val people: StateFlow<List<Person>> get() = _people

    private val _selected = MutableStateFlow<Person?>(null)
    val selected: StateFlow<Person?> get() = _selected

    private val api = RetrofitClient.instance.create(PersonApi::class.java)
    private val repository = PersonRepository(api, application)

    init {
        fetchAll()
    }

    fun fetchAll() {
        viewModelScope.launch {
            try {
                _people.value = repository.getAll()
            } catch (_: Exception) {
            }
        }
    }

    fun select(person: Person?) {
        _selected.value = person
    }

    fun create(person: Person, onComplete: (() -> Unit)? = null) {
        viewModelScope.launch {
            try {
                repository.create(person)
                fetchAll()
                onComplete?.invoke()
            } catch (_: Exception) {}
        }
    }

    fun update(id: Int, person: Person, onComplete: (() -> Unit)? = null) {
        viewModelScope.launch {
            try {
                repository.update(id, person)
                fetchAll()
                onComplete?.invoke()
            } catch (_: Exception) {}
        }
    }

    fun delete(id: Int, onComplete: (() -> Unit)? = null) {
        viewModelScope.launch {
            try {
                repository.delete(id)
                fetchAll()
                onComplete?.invoke()
            } catch (_: Exception) {}
        }
    }
}