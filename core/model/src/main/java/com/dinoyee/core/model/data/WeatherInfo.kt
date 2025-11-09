package com.dinoyee.core.model.data

import kotlinx.serialization.Serializable

@Serializable
data class WeatherInfo(
    val name: String,
    val time: String,
    val temperature2m: Double,
    val temperature2mMax: Double,
    val temperature2mMin: Double,
    val weatherCode: Int,
    val daily: List<DailyInfo>
)

@Serializable
data class DailyInfo(
    val time: String,
    val temperature2mMax: Double,
    val temperature2mMin: Double,
    val weatherCode: Int,
)
