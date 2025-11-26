package com.example.weatherapp.data.local

import com.example.weatherapp.domain.models.WeatherCurrentDay
import com.example.weatherapp.domain.models.WeatherOneDay
import com.example.weatherapp.domain.models.WeatherThreeDays
import kotlinx.coroutines.flow.Flow

interface DBStorage {
    fun getWeatherCurrentDay(): Flow<WeatherCurrentDay?>
    suspend fun insertWeatherCurrentDay(weather: WeatherCurrentDay)

    suspend fun insertWeatherOneDay(weather: WeatherOneDay)
    fun getWeatherOneDay(): Flow<WeatherOneDay?>

    suspend fun insertWeatherThreeDays(weather: WeatherThreeDays)
    fun getWeatherThreeDays(): Flow<WeatherThreeDays?>

}