package com.example.todoweathercompose.domain.usecase

import com.example.todoweathercompose.domain.model.Weather
import com.example.todoweathercompose.domain.repository.WeatherRepository
import javax.inject.Inject

class GetWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository
) {
    suspend operator fun invoke(): Weather {
        return repository.getWeather()
    }
}