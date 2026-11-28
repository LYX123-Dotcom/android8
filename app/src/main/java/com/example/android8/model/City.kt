package com.example.android8.model

data class City(
    val area_code: String? = null,
    val city_code: String = "",
    val city_name: String = "",
    val ctime: String? = null,
    val id: Int = 0,
    val pid: Int = 0,
    val post_code: String? = null
) {
    override fun toString(): String {
        return city_name
    }
}
