package com.example.weatherapp.data.remote.models

import com.google.gson.annotations.SerializedName

data class WeatherCurrentDayAllInfoPOJO(
    @SerializedName("location")
    val location: LocationPOJO,

    @SerializedName("current")
    val current: WeatherCurrentDayPOJO,
)
