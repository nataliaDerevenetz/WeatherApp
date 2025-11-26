package com.example.weatherapp.data.local.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class WeatherCurrentDayEntity(
    @PrimaryKey(autoGenerate = false)
    val name: String,
    @ColumnInfo val tempC: String,
    @ColumnInfo val feelslikeC: String,
    @ColumnInfo val time: Long,
    @ColumnInfo val text: String,
    @ColumnInfo val icon: String
)
