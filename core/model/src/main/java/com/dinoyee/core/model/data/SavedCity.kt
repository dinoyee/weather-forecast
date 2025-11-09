package com.dinoyee.core.model.data

import kotlinx.serialization.Serializable

@Serializable
data class SavedCity(
    val id: Int,
    val name: String,
    val latitude: Double,
    val longitude: Double
)
