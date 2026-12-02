package com.example.rinconsur.data.repository

import com.example.rinconsur.data.model.UsoProbadorDto
import com.example.rinconsur.data.remote.RetrofitInstance

open class UsoProbadorRepository {
    suspend fun getUsos(): List<UsoProbadorDto> = RetrofitInstance.api.getUsos()

    suspend fun getUso(id: Long): UsoProbadorDto = RetrofitInstance.api.getUso(id)

    suspend fun createUso(uso: UsoProbadorDto): UsoProbadorDto = RetrofitInstance.api.createUso(uso)

    suspend fun updateUso(id: Long, uso: UsoProbadorDto): UsoProbadorDto =
        RetrofitInstance.api.updateUso(id, uso)

    suspend fun deleteUso(id: Long): Boolean = RetrofitInstance.api.deleteUso(id).isSuccessful
}
