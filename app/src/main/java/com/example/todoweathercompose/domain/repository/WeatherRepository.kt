package com.example.todoweathercompose.domain.repository

import com.example.todoweathercompose.domain.model.Weather

interface WeatherRepository {

    suspend fun getWeather(): Weather
}