package com.example.weatherapp.data.mappers

import com.example.weatherapp.data.local.models.WeatherCurrentDayEntity
import com.example.weatherapp.data.remote.models.WeatherCurrentDayAllInfoPOJO
import com.example.weatherapp.domain.models.WeatherCurrentDay

fun WeatherCurrentDayAllInfoPOJO.toWeatherCurrentDay(): WeatherCurrentDay {
    return WeatherCurrentDay(tempC = current.tempC, feelslikeC = current.feelslikeC,
        time = location.time, text = current.condition.text, icon = current.condition.icon, name = location.name )
}

fun WeatherCurrentDay.toWeatherCurrentDayEntity(): WeatherCurrentDayEntity {
    return WeatherCurrentDayEntity(name = name, tempC = tempC, feelslikeC = feelslikeC,time=time,text=text,icon=icon)
}

fun WeatherCurrentDayEntity.toWeatherCurrentDay(): WeatherCurrentDay {
    return WeatherCurrentDay(name = name, tempC = tempC, feelslikeC = feelslikeC,time=time,text=text,icon=icon)
}