package com.example.weatherapp.data.local

import androidx.room.withTransaction
import com.example.weatherapp.data.local.dao.WeatherCurrentDayDao
import com.example.weatherapp.data.local.dao.WeatherHourDao
import com.example.weatherapp.data.local.dao.WeatherHourThreeDaysDao
import com.example.weatherapp.data.local.dao.WeatherOneDayDao
import com.example.weatherapp.data.local.dao.WeatherThreeDaysDao
import com.example.weatherapp.data.local.db.WeatherRoomDatabase
import com.example.weatherapp.data.local.models.WeatherThreeDaysEntity
import com.example.weatherapp.data.mappers.toWeatherCurrentDay
import com.example.weatherapp.data.mappers.toWeatherCurrentDayEntity
import com.example.weatherapp.data.mappers.toWeatherHourEntity
import com.example.weatherapp.data.mappers.toWeatherHourThreeDaysEntity
import com.example.weatherapp.data.mappers.toWeatherOneDay
import com.example.weatherapp.data.mappers.toWeatherOneDayEntity
import com.example.weatherapp.data.mappers.toWeatherThreeDays
import com.example.weatherapp.domain.models.WeatherCurrentDay
import com.example.weatherapp.domain.models.WeatherOneDay
import com.example.weatherapp.domain.models.WeatherThreeDays
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DBStorageImpl @Inject constructor(
    private val weatherRoomDatabase: WeatherRoomDatabase,
    private val weatherCurrentDayDao: WeatherCurrentDayDao,
    private val weatherHourDao: WeatherHourDao,
    private val weatherOneDayDao: WeatherOneDayDao,
    private val weatherHourThreeDaysDao: WeatherHourThreeDaysDao,
    private val weatherThreeDaysDao: WeatherThreeDaysDao,
    ) : DBStorage
{
    override fun getWeatherCurrentDay(): Flow<WeatherCurrentDay?> {
        return weatherCurrentDayDao.getWeather().map { it?.toWeatherCurrentDay() }
    }

    override suspend fun insertWeatherCurrentDay(weather: WeatherCurrentDay) {
        weatherCurrentDayDao.insert(weather.toWeatherCurrentDayEntity())
    }

    override suspend fun insertWeatherOneDay(weather: WeatherOneDay) {
        weatherRoomDatabase.withTransaction {
            weatherHourDao.clearAll()
            weatherOneDayDao.insert(weather.toWeatherOneDayEntity())
            weatherHourDao.insert(weather.hours.map{ it?.toWeatherHourEntity(weather.name)!!})
        }
    }

    override fun getWeatherOneDay(): Flow<WeatherOneDay?> {
        return weatherOneDayDao.getAll().map { it?.toWeatherOneDay() }
    }

    override suspend fun insertWeatherThreeDays(weather: WeatherThreeDays) {
        weatherRoomDatabase.withTransaction {
            weatherThreeDaysDao.clearAll()

            val list = weather.days.map {
                WeatherThreeDaysEntity(date = it?.date?.time ?: 0L, name = weather.name)
            }

            weatherThreeDaysDao.insert(list)

            weather.days.forEach {
                it1 ->
                val hours = it1?.hours?.map{ it?.toWeatherHourThreeDaysEntity(it1.date.time)!!}
                hours?.let {
                    weatherHourThreeDaysDao.insert(hours)
                }
            }
        }
    }

    override fun getWeatherThreeDays(): Flow<WeatherThreeDays?> = weatherThreeDaysDao.getAll().map{ it?.toWeatherThreeDays() }

}