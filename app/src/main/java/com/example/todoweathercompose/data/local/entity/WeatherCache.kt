package com.example.todoweathercompose.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "weather_cache")
data class WeatherCache(
    @PrimaryKey val id: Int = 1, // Fixed ID for single entry
    val tempC: String,
    val humidity: String,
    val windSpeedKmph: String,
    val description: String,
    val timestamp: Long
)