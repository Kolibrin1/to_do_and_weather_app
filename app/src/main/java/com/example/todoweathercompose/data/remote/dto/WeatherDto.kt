package com.example.todoweathercompose.data.remote.dto

import com.google.gson.annotations.SerializedName

data class WeatherDto(
    @SerializedName("current_condition")
    val currentCondition: List<CurrentCondition>
)

data class CurrentCondition(
    @SerializedName("temp_C")
    val tempC: String,
    @SerializedName("humidity")
    val humidity: String,
    @SerializedName("windspeedKmph")
    val windSpeedKmph: String,
    @SerializedName("weatherDesc")
    val weatherDesc: List<WeatherDesc>
)

data class WeatherDesc(
    @SerializedName("value")
    val value: String
)