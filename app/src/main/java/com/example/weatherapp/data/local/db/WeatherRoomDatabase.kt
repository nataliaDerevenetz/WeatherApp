package com.example.weatherapp.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.weatherapp.data.local.dao.WeatherCurrentDayDao
import com.example.weatherapp.data.local.dao.WeatherHourDao
import com.example.weatherapp.data.local.dao.WeatherHourThreeDaysDao
import com.example.weatherapp.data.local.dao.WeatherOneDayDao
import com.example.weatherapp.data.local.dao.WeatherThreeDaysDao
import com.example.weatherapp.data.local.models.WeatherCurrentDayEntity
import com.example.weatherapp.data.local.models.WeatherHourEntity
import com.example.weatherapp.data.local.models.WeatherHourThreeDaysEntity
import com.example.weatherapp.data.local.models.WeatherOneDayEntity
import com.example.weatherapp.data.local.models.WeatherThreeDaysEntity

@Database(entities = [WeatherCurrentDayEntity::class,
    WeatherHourEntity::class, WeatherOneDayEntity::class, WeatherThreeDaysEntity::class,
    WeatherHourThreeDaysEntity::class], version = 1,exportSchema = false)
abstract class WeatherRoomDatabase: RoomDatabase() {
    abstract fun weatherCurrentDayDao() : WeatherCurrentDayDao
    abstract fun weatherHourDao() : WeatherHourDao
    abstract fun weatherOneDayDao() : WeatherOneDayDao
    abstract fun weatherHourThreeDaysDao() : WeatherHourThreeDaysDao
    abstract fun weatherThreeDaysDao() : WeatherThreeDaysDao
}