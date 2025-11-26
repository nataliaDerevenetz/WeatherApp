package com.example.weatherapp.data.remote

import com.example.weatherapp.data.remote.models.WeatherCurrentDayAllInfoPOJO
import com.example.weatherapp.data.remote.models.WeatherForecastAllInfoPOJO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherService {
    @GET("current.json")
    suspend fun getWeatherCurrentDay(@Query("key") key:String, @Query("q") q:String): Response<WeatherCurrentDayAllInfoPOJO>


    @GET("forecast.json")
    suspend fun getWeatherForecast(@Query("key") key:String, @Query("q") q:String, @Query("days") days:Int): Response<WeatherForecastAllInfoPOJO>

}