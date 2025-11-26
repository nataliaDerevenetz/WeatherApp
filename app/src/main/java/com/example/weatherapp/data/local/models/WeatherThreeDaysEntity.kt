package com.example.weatherapp.data.local.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class WeatherThreeDaysEntity(
    @PrimaryKey(autoGenerate = false)
    val date: Long,
    @ColumnInfo val name: String
)
