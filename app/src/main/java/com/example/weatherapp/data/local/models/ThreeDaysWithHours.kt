package com.example.weatherapp.data.local.models

import androidx.room.Embedded
import androidx.room.Relation

data class ThreeDaysWithHours(
    @Embedded val info: WeatherThreeDaysEntity,
    @Relation(
        parentColumn = "date",
        entityColumn = "date")
    val hours: List<WeatherHourThreeDaysEntity>?
)
