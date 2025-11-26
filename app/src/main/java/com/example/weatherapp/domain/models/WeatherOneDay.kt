package com.example.weatherapp.domain.models

import java.util.Date

data class WeatherOneDay(
    val name: String = "",
    val date: Date = Date(),
    val hours: List<WeatherHour?> = listOf(null)
)
