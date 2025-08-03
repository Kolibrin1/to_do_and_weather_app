package com.example.todoweathercompose.domain.model

data class Weather(
    val tempC: String,
    val humidity: String,
    val windSpeedKmph: String,
    val description: String
)