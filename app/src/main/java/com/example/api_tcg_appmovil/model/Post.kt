package com.example.api_tcg_appmovil.model

data class Post(
    val id: Int,
    val productId: Int,
    val nombre: String,
    val precio: Double,
    val descripcion: String
)
