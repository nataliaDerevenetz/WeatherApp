package com.example.weatherapp.utils

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Date
import kotlin.math.roundToInt

fun String.roundTemp():String {
    return this.toDouble().roundToInt().toString()
}

fun Date.toStringFormatter(): String {
    val pattern = "dd/MM/yyyy"
    val formatter = DateTimeFormatter.ofPattern(pattern)
    val localDateTime = Instant.ofEpochSecond(this.time)
        .atZone(ZoneId.systemDefault())
        .toLocalDateTime()
    return localDateTime.format(formatter).toString()
}