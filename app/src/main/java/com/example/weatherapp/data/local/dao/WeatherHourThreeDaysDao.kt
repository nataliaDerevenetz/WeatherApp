package com.example.weatherapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.weatherapp.data.local.models.WeatherHourThreeDaysEntity

@Dao
interface WeatherHourThreeDaysDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(hours: List<WeatherHourThreeDaysEntity>)
}