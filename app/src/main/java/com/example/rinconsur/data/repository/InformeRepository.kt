package com.example.rinconsur.data.repository

import com.example.rinconsur.data.model.Informe
import com.example.rinconsur.data.remote.RetrofitInstance

open class InformeRepository {
    suspend fun getInformes(): List<Informe> = RetrofitInstance.api.getInformes()

    suspend fun getInforme(id: Long): Informe = RetrofitInstance.api.getInforme(id)

    suspend fun createInforme(informe: Informe): Informe = RetrofitInstance.api.createInforme(informe)

    suspend fun updateInforme(id: Long, informe: Informe): Informe =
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
    ): Informe {
        val unificado = maxOf(probadoresUsados, personasIngresaron)
        return createInforme(
            Informe(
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
}
