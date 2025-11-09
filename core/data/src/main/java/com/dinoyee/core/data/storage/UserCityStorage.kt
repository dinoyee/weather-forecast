package com.dinoyee.core.data.storage

import android.content.Context
import android.content.SharedPreferences
import com.dinoyee.core.model.data.SavedCity
import kotlinx.serialization.json.Json
import androidx.core.content.edit
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class UserCityStorage(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
    private val keyCities = "cities"
    private val json = Json { ignoreUnknownKeys = true }

    fun getCities(): List<SavedCity> {
        val jsonString = prefs.getString(keyCities, null)
        val list = if (jsonString.isNullOrEmpty()) {
            emptyList()
        } else {
            runCatching {
                json.decodeFromString<List<SavedCity>>(jsonString)
            }.getOrElse { emptyList() }
        }

        // ✅ 若是空的，補上預設城市：臺北 + 臺中
        return list.ifEmpty {
            val defaultCities = listOf(
                SavedCity(
                    id = 1668341,
                    name = "臺北市",
                    latitude = 25.0330,
                    longitude = 121.5654
                )
            )
            prefs.edit {
                putString(keyCities, json.encodeToString(defaultCities))
            }
            defaultCities
        }
    }

    fun addCity(city: SavedCity) {
        val current = getCities().toMutableList()
        val index = current.indexOfFirst { it.id == city.id }
        if (index >= 0) current[index] = city else current.add(city)
        prefs.edit { putString(keyCities, json.encodeToString(current)) }
    }

    fun observeCities(): Flow<List<SavedCity>> = callbackFlow {
        val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            if (key == keyCities) trySend(getCities())
        }
        prefs.registerOnSharedPreferenceChangeListener(listener)
        trySend(getCities())
        awaitClose { prefs.unregisterOnSharedPreferenceChangeListener(listener) }
    }
}