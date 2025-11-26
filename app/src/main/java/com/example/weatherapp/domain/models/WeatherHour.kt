package com.example.weatherapp.domain.models

data class WeatherHour(
    val time: Long =0L,
    val tempC: String = "",
    val feelslikeC: String = "",
    val hour: Int = 0,
    val text: String = "",
    val icon: String = ""
)
