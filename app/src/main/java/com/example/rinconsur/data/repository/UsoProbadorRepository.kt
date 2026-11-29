package com.example.rinconsur.data.repository

import com.example.rinconsur.data.model.UsoProbador
import com.example.rinconsur.data.remote.RetrofitInstance

open class UsoProbadorRepository {
    suspend fun getUsos(): List<UsoProbador> = RetrofitInstance.api.getUsos()

    suspend fun getUso(id: Long): UsoProbador = RetrofitInstance.api.getUso(id)

    suspend fun createUso(uso: UsoProbador): UsoProbador = RetrofitInstance.api.createUso(uso)

    suspend fun updateUso(id: Long, uso: UsoProbador): UsoProbador =
        RetrofitInstance.api.updateUso(id, uso)

    suspend fun deleteUso(id: Long): Boolean = RetrofitInstance.api.deleteUso(id).isSuccessful
}
