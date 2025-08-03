package com.example.todoweathercompose.presentation.ui.weather

import com.example.todoweathercompose.domain.model.Weather

data class WeatherState(
    val weather: Weather? = null,
    val isLoading: Boolean = false,
    val error: String = ""
)