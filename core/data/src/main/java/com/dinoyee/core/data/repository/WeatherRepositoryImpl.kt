package com.dinoyee.core.data.repository

import kotlinx.coroutines.Dispatchers
import com.dinoyee.core.model.data.DailyInfo
import com.dinoyee.core.model.data.WeatherInfo
import com.dinoyee.core.network.retrofit.RetrofitNetwork
import kotlinx.coroutines.withContext

class WeatherRepositoryImpl : WeatherRepository {
    override suspend fun getWeather(
        cityName: String,
        lat: Double,
        lon: Double
    ): WeatherInfo =
        withContext(Dispatchers.IO) {
            val res = RetrofitNetwork.getWeather(lat, lon)
            WeatherInfo(
                name = cityName,
                time = res.daily.time.firstOrNull() ?: "",
                temperature2m = res.current.temperature,
                temperature2mMax = res.daily.temperatureMax.firstOrNull() ?: 0.0,
                temperature2mMin = res.daily.temperatureMin.firstOrNull() ?: 0.0,
                weatherCode = res.current.weatherCode,
                daily = res.daily.time.mapIndexed { index, date ->
                    DailyInfo(
                        time = date,
                        temperature2mMax = res.daily.temperatureMax.getOrNull(index) ?: 0.0,
                        temperature2mMin = res.daily.temperatureMin.getOrNull(index) ?: 0.0,
                        weatherCode = res.daily.weatherCode.getOrNull(index) ?: 0
                    )
                }
            )
        }

}