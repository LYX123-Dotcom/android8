package com.example.android8.model

data class Yesterday(
    val aqi: Int = 0,
    val date: String = "",
    val fl: String = "",
    val fx: String = "",
    val high: String = "",
    val low: String = "",
    val notice: String = "",
    val sunrise: String = "",
    val sunset: String = "",
    val type: String = "",
    val week: String = "",
    val ymd: String = ""
) {
    override fun toString(): String {
        return "$week: $low $high $type"
    }
}
