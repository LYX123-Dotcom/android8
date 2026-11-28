package com.example.android8.model

data class Weather(
    val cityInfo: CityInfo? = null,
    val data: Data? = null,
    val date: String = "",
    val message: String = "",
    val status: Int = 0,
    val time: String = ""
)
