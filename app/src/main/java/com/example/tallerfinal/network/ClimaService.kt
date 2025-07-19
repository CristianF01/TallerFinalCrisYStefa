package com.example.tallerfinal.network

import retrofit2.http.GET
import retrofit2.http.Query

interface ClimaService {
    @GET("weather")
    suspend fun obtenerClima(
        @Query("q") ciudad: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): ClimaResponse
}