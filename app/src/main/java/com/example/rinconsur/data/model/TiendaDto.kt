package com.example.rinconsur.data.model

data class TiendaDto(
    val id: Long? = null,
    val nombre: String,
    val categoria: String,
    val tieneProbadores: Boolean = false
)
