package com.example.examen.ui.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen.data.model.Item
import com.example.examen.data.repository.ItemRepository
import kotlinx.coroutines.launch

class ItemViewModel(private val repository: ItemRepository) : ViewModel() {

    private val _personajes = MutableLiveData<List<Item>>()
    val personajes: LiveData<List<Item>> get() = _personajes

    init {
        cargarDatos()
    }

    fun cargarDatos() {
        viewModelScope.launch {

            try {
                val response = repository.obtenerItems()
                val lista = response.results

                if (lista.isEmpty()) {
                    _personajes.postValue(emptyList())

                } else {

                    _personajes.postValue(lista.take(20))

                }
            } catch (e: Exception) {
                android.util.Log.e("RecetasApp", "Error: ${e.message}", e)

            }
        }
    }

}