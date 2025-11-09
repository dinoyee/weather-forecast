package com.dinoyee.core.data.repository

import android.content.Context
import com.dinoyee.core.data.storage.UserCityStorage
import com.dinoyee.core.model.data.WeatherInfo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

class HomeRepositoryImpl(
    context: Context,
) : HomeRepository {
    private val userCityStorage: UserCityStorage = UserCityStorage(context)
    private val weatherRepository: WeatherRepository = WeatherRepositoryImpl()
    override fun observeCitiesWeather(): Flow<List<WeatherInfo>> =
        userCityStorage.observeCities().flatMapLatest { cities ->
            flow {
                while (true) {
                    val weatherList = withContext(Dispatchers.IO) {
                        cities.mapNotNull { city ->
                            runCatching {
                                weatherRepository.getWeather(city.name, city.latitude, city.longitude)
                            }.getOrNull()
                        }
                    }
                    emit(weatherList)
                    delay(5 * 60 * 1000)
                }
            }
        }
}