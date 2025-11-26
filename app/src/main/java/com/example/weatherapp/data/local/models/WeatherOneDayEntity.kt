package com.example.weatherapp.data.local.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class WeatherOneDayEntity(
    @PrimaryKey(autoGenerate = false)
    val name: String,
    @ColumnInfo val date: Long,
)

