package com.example.examen.data.repository

import com.example.examen.data.network.ApiService

class ItemRepository(
    private val api: ApiService
) {
    suspend fun obtenerItems() =
        api.getItems()

}