package com.example.weatherapp.data.remote.models

import com.google.gson.annotations.SerializedName

data class WeatherCurrentDayPOJO(
    @SerializedName("temp_c")
    val tempC: String,

    @SerializedName("feelslike_c")
    val feelslikeC: String,

    @SerializedName("condition")
    val condition: ConditionPOJO,

)