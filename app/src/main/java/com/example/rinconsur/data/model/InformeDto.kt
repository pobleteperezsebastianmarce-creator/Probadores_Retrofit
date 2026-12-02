package com.example.rinconsur.data.model

data class InformeDto(
    val id: Long? = null,
    val usuario: String,
    val nombreTrabajador: String = "",
    val tienda: String,
    val seccion: String,
    val fechaMillis: Long,
    val probadoresUsados: Int,
    val excesosTiempo: Int,
    val personasIngresaron: Int
)
