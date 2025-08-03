package com.example.todoweathercompose.data.local

import com.example.todoweathercompose.data.local.entity.WeatherCache
import com.example.todoweathercompose.domain.model.Weather
import javax.inject.Inject

class LocalWeatherDataSource @Inject constructor(
    private val weatherDao: WeatherDao
) {

    suspend fun getWeather(): WeatherCache? {
        return weatherDao.getWeatherCache()
    }

    suspend fun saveWeather(weather: Weather, timestamp: Long) {
        weatherDao.insertWeatherCache(
            WeatherCache(
                tempC = weather.tempC,
                humidity = weather.humidity,
                windSpeedKmph = weather.windSpeedKmph,
                description = weather.description,
                timestamp = timestamp
            )
        )
    }
}