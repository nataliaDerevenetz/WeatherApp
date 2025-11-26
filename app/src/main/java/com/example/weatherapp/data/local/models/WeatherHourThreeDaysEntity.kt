package com.example.weatherapp.data.local.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(indices = [Index(value = ["date"])],
    foreignKeys = [
        ForeignKey(
            entity = WeatherThreeDaysEntity::class,
            parentColumns = arrayOf("date"),
            childColumns = arrayOf("date"),
            onUpdate = ForeignKey.CASCADE,
            onDelete = ForeignKey.CASCADE
        )])
data class WeatherHourThreeDaysEntity(
    @PrimaryKey(autoGenerate = false)
    val time: Long,
    @ColumnInfo val hour: Int,
    @ColumnInfo val date: Long,
    @ColumnInfo val tempC: String,
    @ColumnInfo val feelslikeC: String,
    @ColumnInfo val text: String,
    @ColumnInfo val icon: String,
)