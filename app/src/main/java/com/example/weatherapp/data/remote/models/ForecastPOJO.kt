package com.example.weatherapp.data.remote.models

import com.google.gson.annotations.SerializedName

data class ForecastPOJO(
    @SerializedName("forecastday")
    val forecastday: List<ForecastDayPOJO>,
)
