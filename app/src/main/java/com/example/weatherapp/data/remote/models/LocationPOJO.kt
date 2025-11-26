package com.example.weatherapp.data.remote.models

import com.google.gson.annotations.SerializedName

data class LocationPOJO(
    @SerializedName("name")
    val name: String,

    @SerializedName("localtime_epoch")
    val time: Long,

)
