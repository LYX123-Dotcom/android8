package com.example.android8.model

data class Data(
    val shidu: String = "",
    val pm25: Double = 0.0,
    val pm10: Double = 0.0,
    val quality: String = "",
    val wendu: String = "",
    val ganmao: String = "",
    val yesterday: Yesterday? = null,
    val forecast: List<Forecast> = emptyList()
)
