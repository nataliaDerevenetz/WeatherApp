package com.example.weatherapp.domain.models

data class WeatherCurrentDay(
    val tempC: String = "",
    val feelslikeC: String = "",
    val time: Long = 0L,
    val text: String = "",
    val icon: String = "",
    val name: String = "",
)
