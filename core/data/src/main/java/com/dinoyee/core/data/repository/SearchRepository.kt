package com.dinoyee.core.data.repository

import com.dinoyee.core.model.data.SavedCity

interface SearchRepository {
    suspend fun searchLocation(name: String): List<SavedCity>
    suspend fun saveCity(city: SavedCity)
}
