package com.dinoyee.core.network

import com.dinoyee.core.network.model.GeocodingResponse
import com.dinoyee.core.network.model.WeatherResponse

interface NetworkDataSource {
    suspend fun getWeather(lat: Double, lon: Double): WeatherResponse
    suspend fun searchLocation(name: String): GeocodingResponse
}