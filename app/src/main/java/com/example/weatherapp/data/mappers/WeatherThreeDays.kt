package com.example.weatherapp.data.mappers

import com.example.weatherapp.data.local.models.ThreeDaysWithHours
import com.example.weatherapp.data.local.models.WeatherHourThreeDaysEntity
import com.example.weatherapp.domain.models.WeatherDay
import com.example.weatherapp.domain.models.WeatherHour
import com.example.weatherapp.domain.models.WeatherThreeDays
import java.time.Instant
import java.time.ZoneId
import java.util.Date

fun WeatherHour.toWeatherHourThreeDaysEntity(date:Long): WeatherHourThreeDaysEntity {
    val localDateTime = Instant.ofEpochSecond(time)
        .atZone(ZoneId.systemDefault())
        .toLocalDateTime()
    return WeatherHourThreeDaysEntity(tempC = tempC, feelslikeC = feelslikeC, hour =localDateTime.hour, text = text,
        icon = icon, time = time, date=date)
}

fun  WeatherHourThreeDaysEntity.toWeatherHour(): WeatherHour {
    return WeatherHour(time = time, tempC = tempC, feelslikeC = feelslikeC, hour = hour, text = text, icon = icon)
}

fun List<ThreeDaysWithHours>.toWeatherThreeDays(): WeatherThreeDays? {
    if (this.isEmpty()) return null
    var name = ""
    val days = mutableListOf<WeatherDay?>()
    this.forEach {
        name = it.info.name
        days.add(WeatherDay(date = Date(it.info.date), hours = it.hours?.map{it1 -> it1.toWeatherHour()} ?: listOf(null) ))
    }
    return WeatherThreeDays(name = name, days = days)
}
