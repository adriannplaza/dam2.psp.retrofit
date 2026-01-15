package com.psp.retrofit25

import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class CochesApiTest {

    private lateinit var mockWebServer: MockWebServer
    private lateinit var api: CochesApi

    @Before
    fun setup() {
        mockWebServer = MockWebServer()
        mockWebServer.start()

        val retrofit = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        api = retrofit.create(CochesApi::class.java)
    }

    @After
    fun tearDown() {
        mockWebServer.shutdown()
    }

    @Test
    fun `buscarCoches funciona y devuelve datos`() = runTest {
        // Simulamos que el servidor responde correctamente
        val json = """[{"id": 1, "matricula": "TEST", "color": "Rojo", "extras": "-", "caballos": 100}]"""
        mockWebServer.enqueue(MockResponse().setBody(json).setResponseCode(200))

        val respuesta = api.buscarCoches()
        assertTrue(respuesta.isSuccessful)
        assertEquals("TEST", respuesta.body()?.get(0)?.matricula)
    }
}