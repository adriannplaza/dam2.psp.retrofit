package com.psp.retrofit25

import retrofit2.Response
import retrofit2.http.*

interface CochesApi {
    @GET("coches")
    suspend fun buscarCoches(
        @Query("id") id: Int? = null,
        @Query("matricula") matricula: String? = null,
        @Query("color") color: String? = null,
        @Query("extras") extras: String? = null,
        @Query("caballos") caballos: Int? = null
    ): Response<List<Coche>>

    @POST("coches")
    suspend fun crearCoche(@Body coche: Coche): Response<Void>

    @PUT("coches")
    suspend fun modificarCoche(@Body coche: Coche): Response<Void>

    @DELETE("coches/{id}")
    suspend fun eliminarCoche(@Path("id") id: Int): Response<Void>
}