package com.example.rinconsur.data.remote

import com.example.rinconsur.data.model.Informe
import com.example.rinconsur.data.model.Tienda
import com.example.rinconsur.data.model.Trabajador
import com.example.rinconsur.data.model.UsoProbador
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @GET("api/tiendas")
    suspend fun getTiendas(): List<Tienda>

    @GET("api/tiendas/{id}")
    suspend fun getTienda(@Path("id") id: Long): Tienda

    @POST("api/tiendas")
    suspend fun createTienda(@Body tienda: Tienda): Tienda

    @PUT("api/tiendas/{id}")
    suspend fun updateTienda(@Path("id") id: Long, @Body tienda: Tienda): Tienda

    @DELETE("api/tiendas/{id}")
    suspend fun deleteTienda(@Path("id") id: Long): Response<Unit>

    @GET("api/trabajadores")
    suspend fun getTrabajadores(): List<Trabajador>

    @GET("api/trabajadores/{id}")
    suspend fun getTrabajador(@Path("id") id: Long): Trabajador

    @POST("api/trabajadores")
    suspend fun createTrabajador(@Body trabajador: Trabajador): Trabajador

    @PUT("api/trabajadores/{id}")
    suspend fun updateTrabajador(@Path("id") id: Long, @Body trabajador: Trabajador): Trabajador

    @DELETE("api/trabajadores/{id}")
    suspend fun deleteTrabajador(@Path("id") id: Long): Response<Unit>

    @GET("api/informes")
    suspend fun getInformes(): List<Informe>

    @GET("api/informes/{id}")
    suspend fun getInforme(@Path("id") id: Long): Informe

    @POST("api/informes")
    suspend fun createInforme(@Body informe: Informe): Informe

    @PUT("api/informes/{id}")
    suspend fun updateInforme(@Path("id") id: Long, @Body informe: Informe): Informe

    @DELETE("api/informes/{id}")
    suspend fun deleteInforme(@Path("id") id: Long): Response<Unit>

    @GET("api/usos-probadores")
    suspend fun getUsos(): List<UsoProbador>

    @GET("api/usos-probadores/{id}")
    suspend fun getUso(@Path("id") id: Long): UsoProbador

    @POST("api/usos-probadores")
    suspend fun createUso(@Body uso: UsoProbador): UsoProbador

    @PUT("api/usos-probadores/{id}")
    suspend fun updateUso(@Path("id") id: Long, @Body uso: UsoProbador): UsoProbador

    @DELETE("api/usos-probadores/{id}")
    suspend fun deleteUso(@Path("id") id: Long): Response<Unit>
}
