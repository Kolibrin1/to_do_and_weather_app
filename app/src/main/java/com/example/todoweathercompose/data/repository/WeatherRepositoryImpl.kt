package com.example.todoweathercompose.data.repository

import com.example.todoweathercompose.data.local.LocalWeatherDataSource
import com.example.todoweathercompose.data.remote.RemoteWeatherDataSource
import com.example.todoweathercompose.data.remote.WeatherApi
import com.example.todoweathercompose.data.remote.dto.WeatherDto
import com.example.todoweathercompose.domain.model.Weather
import com.example.todoweathercompose.domain.repository.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val localDataSource: LocalWeatherDataSource,
    private val remoteDataSource: RemoteWeatherDataSource
) : WeatherRepository {

    override suspend fun getWeather(): Weather {
        val cache = localDataSource.getWeather()
        val currentTime = System.currentTimeMillis()
        val tenMinutesAgo = currentTime - 10 * 60 * 1000

        return if (cache != null && cache.timestamp > tenMinutesAgo) {
            Weather(
                tempC = cache.tempC,
                humidity = cache.humidity,
                windSpeedKmph = cache.windSpeedKmph,
                description = cache.description
            )
        } else {
            val weather = remoteDataSource.getWeather()
            localDataSource.saveWeather(weather, currentTime)
            weather
        }
    }
}