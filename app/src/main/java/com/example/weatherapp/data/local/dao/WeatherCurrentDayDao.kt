package com.example.weatherapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.weatherapp.data.local.models.WeatherCurrentDayEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherCurrentDayDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(weather: WeatherCurrentDayEntity)

    @Query("SELECT * FROM weatherCurrentDayEntity LIMIT 1")
    fun getWeather() : Flow<WeatherCurrentDayEntity?>
}