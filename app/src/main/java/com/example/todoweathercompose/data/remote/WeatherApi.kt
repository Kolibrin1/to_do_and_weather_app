package com.example.todoweathercompose.data.remote

import com.example.todoweathercompose.data.remote.dto.WeatherDto
import retrofit2.http.GET
import retrofit2.http.Path

interface WeatherApi {

    @GET("{city}?format=j1")
    suspend fun getWeather(
        @Path("city") city: String = "Krasnodar"
    ): WeatherDto
}