package com.example.weatherapp.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.example.weatherapp.data.local.models.ThreeDaysWithHours
import com.example.weatherapp.data.local.models.WeatherThreeDaysEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherThreeDaysDao {
    @Query("DELETE FROM weatherThreeDaysEntity")
    suspend fun clearAll()

    @Insert
    suspend fun insert(weathers: List<WeatherThreeDaysEntity>)

    @Transaction
    @Query("SELECT * FROM weatherThreeDaysEntity")
    fun getAll() : Flow<List<ThreeDaysWithHours>?>
}