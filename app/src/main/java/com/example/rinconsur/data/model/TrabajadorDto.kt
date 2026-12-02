package com.example.rinconsur.data.model

data class TrabajadorDto(
    val id: Long? = null,
    val nombre: String = "",
    val apellido: String = "",
    val usuario: String,
    val clave: String,
    val tienda: String = "",
    val claveProvisoria: Boolean = true,
    val rol: String = "TRABAJADOR"
)
