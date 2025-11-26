package com.example.weatherapp.data.remote.models

import com.google.gson.annotations.SerializedName

data class WeatherForecastAllInfoPOJO(
    @SerializedName("location")
    val location: LocationPOJO,

    @SerializedName("forecast")
    val forecast: ForecastPOJO,
)
