package com.example.rinconsur.data.model

data class Tienda(
    val id: Long? = null,
    val nombre: String,
    val categoria: String,
    val tieneProbadores: Boolean = false
)
