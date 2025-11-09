package com.dinoyee.core.data.repository

import com.dinoyee.core.model.data.WeatherInfo

interface WeatherRepository {
    suspend fun getWeather(cityName: String, lat: Double, lon: Double): WeatherInfo
}