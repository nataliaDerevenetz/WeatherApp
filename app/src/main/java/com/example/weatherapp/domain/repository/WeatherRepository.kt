package com.example.weatherapp.domain.repository

import com.example.weatherapp.utils.UIResources
import com.example.weatherapp.domain.models.WeatherCurrentDay
import com.example.weatherapp.domain.models.WeatherOneDay
import com.example.weatherapp.domain.models.WeatherThreeDays
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {
    suspend fun getCurrentWeather(): Flow<UIResources<WeatherCurrentDay>>
    fun getCurrentWeatherFromDB(): Flow<WeatherCurrentDay?>

    suspend fun getOneDayWeather():  Flow<UIResources<WeatherOneDay>>
    fun getOneDayWeatherFromDB(): Flow<WeatherOneDay?>

    suspend fun getThreeDaysWeather():  Flow<UIResources<WeatherThreeDays>>
    fun getThreeDaysWeatherFromDB(): Flow<WeatherThreeDays?>
}