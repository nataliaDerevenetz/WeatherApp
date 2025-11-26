package com.example.weatherapp.data.local.models

import androidx.room.Embedded
import androidx.room.Relation

data class OneDayWithHours(
    @Embedded val info: WeatherOneDayEntity,
    @Relation(
        parentColumn = "name",
        entityColumn = "name")
    val hours: List<WeatherHourEntity>?
)