package com.example.rinconsur.data.repository

import com.example.rinconsur.data.model.Trabajador
import com.example.rinconsur.data.remote.RetrofitInstance

open class TrabajadorRepository {
    suspend fun getTrabajadores(): List<Trabajador> = RetrofitInstance.api.getTrabajadores()

    suspend fun getTrabajador(id: Long): Trabajador = RetrofitInstance.api.getTrabajador(id)

    suspend fun createTrabajador(trabajador: Trabajador): Trabajador =
        RetrofitInstance.api.createTrabajador(trabajador)

    suspend fun updateTrabajador(id: Long, trabajador: Trabajador): Trabajador =
        RetrofitInstance.api.updateTrabajador(id, trabajador)

    suspend fun deleteTrabajador(id: Long): Boolean =
        RetrofitInstance.api.deleteTrabajador(id).isSuccessful

    suspend fun publicar(
        nombre: String,
        apellido: String,
        usuario: String,
        clave: String,
        tienda: String,
        claveProvisoria: Boolean,
        rol: String
    ): Trabajador = createTrabajador(
        Trabajador(
            nombre = nombre,
            apellido = apellido,
            usuario = usuario,
            clave = clave,
            tienda = tienda,
            claveProvisoria = claveProvisoria,
            rol = rol
        )
    )

    suspend fun actualizar(
        usuarioOriginal: String,
        nombre: String,
        apellido: String,
        usuario: String,
        clave: String,
        tienda: String,
        claveProvisoria: Boolean,
        rol: String
    ): Trabajador {
        val existente = getTrabajadores().firstOrNull {
            it.usuario.equals(usuarioOriginal, ignoreCase = true)
        }
        val cuerpo = Trabajador(
            id = existente?.id,
            nombre = nombre,
            apellido = apellido,
            usuario = usuario,
            clave = clave,
            tienda = tienda,
            claveProvisoria = claveProvisoria,
            rol = rol
        )
        val id = existente?.id
        return if (id != null) updateTrabajador(id, cuerpo) else createTrabajador(cuerpo)
    }

    suspend fun actualizarClave(usuario: String, nuevaClave: String): Trabajador? {
        val existente = getTrabajadores().firstOrNull {
            it.usuario.equals(usuario, ignoreCase = true)
        } ?: return null
        val id = existente.id ?: return null
        return updateTrabajador(
            id,
            existente.copy(clave = nuevaClave, claveProvisoria = false)
        )
    }

    suspend fun borrar(usuario: String): Boolean {
        val id = getTrabajadores().firstOrNull {
            it.usuario.equals(usuario, ignoreCase = true)
        }?.id ?: return false
        return deleteTrabajador(id)
    }
}
