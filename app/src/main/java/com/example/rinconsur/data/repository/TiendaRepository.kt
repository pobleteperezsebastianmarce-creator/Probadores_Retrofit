package com.example.rinconsur.data.repository

import com.example.rinconsur.data.model.TiendaDto
import com.example.rinconsur.data.remote.RetrofitInstance

open class TiendaRepository {
    suspend fun getTiendas(): List<TiendaDto> = RetrofitInstance.api.getTiendas()

    suspend fun getTienda(id: Long): TiendaDto = RetrofitInstance.api.getTienda(id)

    suspend fun createTienda(tienda: TiendaDto): TiendaDto = RetrofitInstance.api.createTienda(tienda)

    suspend fun updateTienda(id: Long, tienda: TiendaDto): TiendaDto =
        RetrofitInstance.api.updateTienda(id, tienda)

    suspend fun deleteTienda(id: Long): Boolean = RetrofitInstance.api.deleteTienda(id).isSuccessful

    suspend fun publicar(nombre: String, categoria: String, tieneProbadores: Boolean): TiendaDto =
        createTienda(
            TiendaDto(
                nombre = nombre,
                categoria = categoria,
                tieneProbadores = tieneProbadores
            )
        )

    suspend fun actualizar(
        nombreOriginal: String,
        nombre: String,
        categoria: String,
        tieneProbadores: Boolean
    ): TiendaDto {
        val existente = getTiendas().firstOrNull { it.nombre.equals(nombreOriginal, ignoreCase = true) }
        val cuerpo = TiendaDto(
            id = existente?.id,
            nombre = nombre,
            categoria = categoria,
            tieneProbadores = tieneProbadores
        )
        val id = existente?.id
        return if (id != null) updateTienda(id, cuerpo) else createTienda(cuerpo)
    }

    suspend fun borrar(nombre: String): Boolean {
        val id = getTiendas().firstOrNull { it.nombre.equals(nombre, ignoreCase = true) }?.id
            ?: return false
        return deleteTienda(id)
    }
}
