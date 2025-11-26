package com.example.weatherapp.domain.models

data class WeatherThreeDays(
    val name: String = "",
    val days: List<WeatherDay?> = listOf(null)
)
