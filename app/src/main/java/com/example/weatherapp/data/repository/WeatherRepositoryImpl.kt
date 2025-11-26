package com.example.weatherapp.data.repository

import com.example.weatherapp.data.local.DBStorage
import com.example.weatherapp.data.mappers.toWeatherCurrentDay
import com.example.weatherapp.data.mappers.toWeatherOneDay
import com.example.weatherapp.data.mappers.toWeatherThreeDays
import com.example.weatherapp.data.remote.WeatherService
import com.example.weatherapp.domain.models.WeatherCurrentDay
import com.example.weatherapp.domain.models.WeatherOneDay
import com.example.weatherapp.domain.models.WeatherThreeDays
import com.example.weatherapp.domain.repository.WeatherRepository
import com.example.weatherapp.utils.Constant
import com.example.weatherapp.utils.UIResources
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val weatherService: WeatherService,
    private val dbStorage: DBStorage,
): WeatherRepository {
    override suspend fun getCurrentWeather(): Flow<UIResources<WeatherCurrentDay>>  = flow {
        try{
            emit(UIResources.Loading)
            val result = weatherService.getWeatherCurrentDay(Constant.KEY, Constant.Q)
            if (result.isSuccessful) {
                val weather = result.body()?.toWeatherCurrentDay() ?: WeatherCurrentDay()
                dbStorage.insertWeatherCurrentDay(weather)
                emit(UIResources.Success( weather))
            } else {
                emit(UIResources.Error("Failed to fetch weather data"))
            }
        } catch (e: Exception) {
            emit(UIResources.Error(e.message.toString()))
        }

    }

    override fun getCurrentWeatherFromDB(): Flow<WeatherCurrentDay?> {
        return dbStorage.getWeatherCurrentDay().flowOn(Dispatchers.IO)
    }

    override suspend fun getOneDayWeather(): Flow<UIResources<WeatherOneDay>> = flow {
        try{
            emit(UIResources.Loading)
            val result = weatherService.getWeatherForecast(Constant.KEY, Constant.Q,1)
            if (result.isSuccessful) {
                val weather = result.body()?.toWeatherOneDay() ?: WeatherOneDay()
                dbStorage.insertWeatherOneDay(weather)
                emit(UIResources.Success( weather))
            } else {
                emit(UIResources.Error("Failed to fetch weather data"))
            }
        } catch (e: Exception) {
            emit(UIResources.Error(e.message.toString()))
        }
    }

    override fun getOneDayWeatherFromDB(): Flow<WeatherOneDay?> {
        return dbStorage.getWeatherOneDay().flowOn(Dispatchers.IO)
    }

    override suspend fun getThreeDaysWeather(): Flow<UIResources<WeatherThreeDays>> = flow {
        try{
            emit(UIResources.Loading)
            val result = weatherService.getWeatherForecast(Constant.KEY, Constant.Q,3)
            if (result.isSuccessful) {
                val weather = result.body()?.toWeatherThreeDays() ?: WeatherThreeDays()
                dbStorage.insertWeatherThreeDays(weather)
                emit(UIResources.Success( weather))
            } else {
                emit(UIResources.Error("Failed to fetch weather data"))
            }
        } catch (e: Exception) {
            emit(UIResources.Error(e.message.toString()))
        }
    }

    override fun getThreeDaysWeatherFromDB(): Flow<WeatherThreeDays?> {
        return dbStorage.getWeatherThreeDays().flowOn(Dispatchers.IO)
    }

}