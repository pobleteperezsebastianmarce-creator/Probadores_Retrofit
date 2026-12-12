package com.example.rinconsur.data.repository

import com.example.rinconsur.data.model.InformeDto
import com.example.rinconsur.data.remote.RetrofitInstance

open class InformeRepository {
    suspend fun getInformes(): List<InformeDto> = RetrofitInstance.api.getInformes()

    suspend fun getInforme(id: Long): InformeDto = RetrofitInstance.api.getInforme(id)

    suspend fun createInforme(informe: InformeDto): InformeDto = RetrofitInstance.api.createInforme(informe)

    suspend fun updateInforme(id: Long, informe: InformeDto): InformeDto =
        RetrofitInstance.api.updateInforme(id, informe)

    suspend fun deleteInforme(id: Long): Boolean = RetrofitInstance.api.deleteInforme(id).isSuccessful

    suspend fun publicar(
        usuario: String,
        nombreTrabajador: String,
        tienda: String,
        seccion: String,
        fechaMillis: Long,
        probadoresUsados: Int,
        excesosTiempo: Int,
        personasIngresaron: Int
    ): InformeDto {
        val unificado = unificarConteo(probadoresUsados, personasIngresaron)
        return createInforme(
            InformeDto(
                usuario = usuario,
                nombreTrabajador = nombreTrabajador,
                tienda = tienda,
                seccion = seccion,
                fechaMillis = fechaMillis,
                probadoresUsados = unificado,
                excesosTiempo = excesosTiempo,
                personasIngresaron = unificado
            )
        )
    }

    fun unificarConteo(probadoresUsados: Int, personasIngresaron: Int): Int =
        maxOf(probadoresUsados, personasIngresaron)
}
