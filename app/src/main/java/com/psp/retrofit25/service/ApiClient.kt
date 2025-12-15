package com.psp.retrofit25.service

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


//private const val BASE_URL = "http://10.0.2.2:8080"
private const val BASE_URL = "https://pokeapi.co/api/v2/"

object ApiClient {

    val instance: ApiService by lazy {

        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        retrofit.create(ApiService::class.java)
        /*
    // Configuración de Retrofit
    private fun getRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
        val apiService = retrofit.create(ApiService::class.java)
*/
    }

}