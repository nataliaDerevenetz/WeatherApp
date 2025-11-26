package com.example.weatherapp.domain.models

import java.util.Date

data class WeatherDay(
    val date: Date = Date(),
    val hours: List<WeatherHour?> = listOf(null)
)
