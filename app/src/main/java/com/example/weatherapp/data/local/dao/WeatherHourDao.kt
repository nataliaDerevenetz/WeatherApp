package com.example.weatherapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.weatherapp.data.local.models.WeatherHourEntity

@Dao
interface WeatherHourDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(hours: List<WeatherHourEntity>)

    @Query("DELETE FROM weatherHourEntity")
    suspend fun clearAll()

}