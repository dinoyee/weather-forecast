package com.dinoyee.core.network.model

import kotlinx.serialization.Serializable

@Serializable
data class GeocodingResponse(
    val results: List<LocationResult>? = null
)

@Serializable
data class LocationResult(
    val id: Long,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String? = null,
    val admin1: String? = null,
    val timezone: String? = null
)