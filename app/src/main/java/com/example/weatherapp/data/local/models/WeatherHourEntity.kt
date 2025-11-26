package com.example.weatherapp.data.local.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(indices = [Index(value = ["name"])],
    foreignKeys = [
        ForeignKey(
            entity = WeatherOneDayEntity::class,
            parentColumns = arrayOf("name"),
            childColumns = arrayOf("name"),
            onUpdate = ForeignKey.CASCADE,
            onDelete = ForeignKey.CASCADE
        )])
data class WeatherHourEntity(
    @PrimaryKey(autoGenerate = false)
    val hour: Int,
    @ColumnInfo val name: String,
    @ColumnInfo val tempC: String,
    @ColumnInfo val feelslikeC: String,
    @ColumnInfo val text: String,
    @ColumnInfo val icon: String,
)
