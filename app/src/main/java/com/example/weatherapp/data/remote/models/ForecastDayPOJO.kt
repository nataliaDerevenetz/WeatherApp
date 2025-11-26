package com.example.weatherapp.data.remote.models

import com.google.gson.annotations.SerializedName

data class ForecastDayPOJO(
    @SerializedName("date_epoch")
    val date: Long,

    @SerializedName("hour")
    val hours: List<HourPOJO>,
)
