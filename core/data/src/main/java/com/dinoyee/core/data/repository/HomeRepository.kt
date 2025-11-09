package com.dinoyee.core.data.repository

import com.dinoyee.core.model.data.WeatherInfo
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    fun observeCitiesWeather(): Flow<List<WeatherInfo>>
}