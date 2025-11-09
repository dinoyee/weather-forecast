package com.dinoyee.core.data.repository

import android.content.Context
import com.dinoyee.core.data.storage.UserCityStorage
import com.dinoyee.core.model.data.SavedCity
import com.dinoyee.core.network.retrofit.RetrofitNetwork
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SearchRepositoryImpl(
    context: Context
) : SearchRepository {
    private val userCityStorage: UserCityStorage = UserCityStorage(context)

    override suspend fun searchLocation(name: String): List<SavedCity> =
        withContext(Dispatchers.IO) {
            val response = RetrofitNetwork.searchLocation(name)
            response.results?.map { locationResult ->
                SavedCity(
                    id = locationResult.id.toInt(),
                    name = locationResult.name,
                    latitude = locationResult.latitude,
                    longitude = locationResult.longitude
                )
            } ?: emptyList()
        }

    override suspend fun saveCity(city: SavedCity) {
        withContext(Dispatchers.IO) {
            userCityStorage.addCity(city)
        }
    }
}
