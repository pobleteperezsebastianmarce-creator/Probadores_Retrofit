package com.example.rinconsur.data.remote

import com.example.rinconsur.data.model.InformeDto
import com.example.rinconsur.data.model.TiendaDto
import com.example.rinconsur.data.model.TrabajadorDto
import com.example.rinconsur.data.model.UsoProbadorDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @GET("api/tiendas")
    suspend fun getTiendas(): List<TiendaDto>

    @GET("api/tiendas/{id}")
    suspend fun getTienda(@Path("id") id: Long): TiendaDto

    @POST("api/tiendas")
    suspend fun createTienda(@Body tienda: TiendaDto): TiendaDto

    @PUT("api/tiendas/{id}")
    suspend fun updateTienda(@Path("id") id: Long, @Body tienda: TiendaDto): TiendaDto

    @DELETE("api/tiendas/{id}")
    suspend fun deleteTienda(@Path("id") id: Long): Response<Unit>

    @GET("api/trabajadores")
    suspend fun getTrabajadores(): List<TrabajadorDto>

    @GET("api/trabajadores/{id}")
    suspend fun getTrabajador(@Path("id") id: Long): TrabajadorDto

    @POST("api/trabajadores")
    suspend fun createTrabajador(@Body trabajador: TrabajadorDto): TrabajadorDto

    @PUT("api/trabajadores/{id}")
    suspend fun updateTrabajador(@Path("id") id: Long, @Body trabajador: TrabajadorDto): TrabajadorDto

    @DELETE("api/trabajadores/{id}")
    suspend fun deleteTrabajador(@Path("id") id: Long): Response<Unit>

    @GET("api/informes")
    suspend fun getInformes(): List<InformeDto>

    @GET("api/informes/{id}")
    suspend fun getInforme(@Path("id") id: Long): InformeDto

    @POST("api/informes")
    suspend fun createInforme(@Body informe: InformeDto): InformeDto

    @PUT("api/informes/{id}")
    suspend fun updateInforme(@Path("id") id: Long, @Body informe: InformeDto): InformeDto

    @DELETE("api/informes/{id}")
    suspend fun deleteInforme(@Path("id") id: Long): Response<Unit>

    @GET("api/usos-probadores")
    suspend fun getUsos(): List<UsoProbadorDto>

    @GET("api/usos-probadores/{id}")
    suspend fun getUso(@Path("id") id: Long): UsoProbadorDto

    @POST("api/usos-probadores")
    suspend fun createUso(@Body uso: UsoProbadorDto): UsoProbadorDto

    @PUT("api/usos-probadores/{id}")
    suspend fun updateUso(@Path("id") id: Long, @Body uso: UsoProbadorDto): UsoProbadorDto

    @DELETE("api/usos-probadores/{id}")
    suspend fun deleteUso(@Path("id") id: Long): Response<Unit>
}
