package com.example.todoweathercompose.data.remote

import com.example.todoweathercompose.data.remote.dto.WeatherDto
import com.example.todoweathercompose.domain.model.Weather
import javax.inject.Inject

class RemoteWeatherDataSource @Inject constructor(
    private val api: WeatherApi
) {

    suspend fun getWeather(): Weather {
        val dto = api.getWeather()
        val current = dto.currentCondition[0]
        return Weather(
            tempC = current.tempC,
            humidity = current.humidity,
            windSpeedKmph = current.windSpeedKmph,
            description = current.weatherDesc[0].value
        )
    }
}