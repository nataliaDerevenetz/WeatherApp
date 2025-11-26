package com.example.weatherapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.weatherapp.data.local.models.OneDayWithHours
import com.example.weatherapp.data.local.models.WeatherOneDayEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherOneDayDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(weather: WeatherOneDayEntity)

    @Transaction
    @Query("SELECT * FROM weatherOneDayEntity")
    fun getAll() : Flow<OneDayWithHours?>

}