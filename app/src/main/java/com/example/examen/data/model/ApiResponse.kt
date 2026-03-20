package com.example.examen.data.model

import com.google.gson.annotations.SerializedName
data class ApiResponse(

    @SerializedName("recipes")
    val results: List<Item>

)