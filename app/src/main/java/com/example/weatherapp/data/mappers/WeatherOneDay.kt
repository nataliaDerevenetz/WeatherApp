package com.example.weatherapp.data.mappers

import com.example.weatherapp.data.local.models.OneDayWithHours
import com.example.weatherapp.data.local.models.WeatherHourEntity
import com.example.weatherapp.data.local.models.WeatherOneDayEntity
import com.example.weatherapp.data.remote.models.HourPOJO
import com.example.weatherapp.data.remote.models.WeatherForecastAllInfoPOJO
import com.example.weatherapp.domain.models.WeatherDay
import com.example.weatherapp.domain.models.WeatherHour
import com.example.weatherapp.domain.models.WeatherOneDay
import com.example.weatherapp.domain.models.WeatherThreeDays
import java.time.Instant
import java.time.ZoneId
import java.util.Date

fun WeatherForecastAllInfoPOJO.toWeatherOneDay(): WeatherOneDay {
    val timestamp = forecast.forecastday.map { it.date }.first()
    val date = Date(timestamp)

    val hours = forecast.forecastday.first().hours.map { it.toWeatherHour() }
    return WeatherOneDay(name = location.name, date = date, hours = hours)
}

fun WeatherForecastAllInfoPOJO.toWeatherThreeDays(): WeatherThreeDays {
    val days = forecast.forecastday.map {
        WeatherDay(date =  Date(it.date), hours = it.hours.map {it1 -> it1.toWeatherHour() })
    }
    return WeatherThreeDays(name = location.name, days = days)
}


fun HourPOJO.toWeatherHour(): WeatherHour {
    val localDateTime = Instant.ofEpochSecond(time)
        .atZone(ZoneId.systemDefault())
        .toLocalDateTime()
    return WeatherHour(tempC = tempC, feelslikeC = feelslikeC, hour =localDateTime.hour, text = condition.text,
        icon = condition.icon, time = time)
}

fun WeatherOneDay.toWeatherOneDayEntity(): WeatherOneDayEntity{
    return WeatherOneDayEntity(name = name, date = date.time)
}

fun  WeatherHour.toWeatherHourEntity(name: String): WeatherHourEntity {
    return  WeatherHourEntity(tempC = tempC, feelslikeC = feelslikeC,hour = hour, text = text, icon = icon,
        name = name)
}

fun OneDayWithHours.toWeatherOneDay(): WeatherOneDay {
    return WeatherOneDay(name = info.name, date = Date(info.date),
        hours = hours?.map{ it.toWeatherHour()} as List<WeatherHour?>)
}

fun WeatherHourEntity.toWeatherHour(): WeatherHour {
    return WeatherHour(tempC = tempC, feelslikeC = feelslikeC,hour = hour, text = text, icon = icon)
}