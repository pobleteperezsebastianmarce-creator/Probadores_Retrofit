package com.example.rinconsur.data.model

data class UsoProbadorDto(
    val id: Long? = null,
    val numeroProbador: Int,
    val usuario: String,
    val tienda: String,
    val seccion: String,
    val prendas: Int,
    val duracionMillis: Long,
    val sePasoTiempo: Boolean,
    val fechaMillis: Long
)
