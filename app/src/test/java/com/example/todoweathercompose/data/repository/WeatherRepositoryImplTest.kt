package com.example.todoweathercompose.data.repository

import com.example.todoweathercompose.data.local.LocalWeatherDataSource
import com.example.todoweathercompose.data.local.entity.WeatherCache
import com.example.todoweathercompose.data.remote.RemoteWeatherDataSource
import com.example.todoweathercompose.domain.model.Weather
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class WeatherRepositoryImplTest {

    private lateinit var localDataSource: LocalWeatherDataSource
    private lateinit var remoteDataSource: RemoteWeatherDataSource
    private lateinit var repository: WeatherRepositoryImpl

    @Before
    fun setUp() {
        localDataSource = mockk()
        remoteDataSource = mockk()
        repository = WeatherRepositoryImpl(localDataSource, remoteDataSource)
    }

    @Test
    fun `get weather from cache if fresh`() = runBlocking {
        val cache = WeatherCache(tempC = "20", humidity = "50", windSpeedKmph = "10", description = "Sunny", timestamp = System.currentTimeMillis())
        coEvery { localDataSource.getWeather() } returns cache

        val result = repository.getWeather()

        assertEquals("20", result.tempC)
    }

    @Test
    fun `get weather from remote if cache stale`() = runBlocking {
        coEvery { localDataSource.getWeather() } returns null
        coEvery { remoteDataSource.getWeather() } returns Weather("20", "50", "10", "Sunny")
        coEvery { localDataSource.saveWeather(any(), any()) } returns Unit

        val result = repository.getWeather()

        assertEquals("20", result.tempC)
    }
}