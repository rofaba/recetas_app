package com.example.examen.data.network

import com.example.examen.data.model.ApiResponse
import retrofit2.http.GET

interface ApiService {
    @GET("recipes")
    suspend fun getItems(): ApiResponse
}