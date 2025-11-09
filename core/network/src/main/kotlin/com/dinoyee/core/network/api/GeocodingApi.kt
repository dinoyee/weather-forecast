package com.dinoyee.core.network.api;

import com.dinoyee.core.network.model.GeocodingResponse;

import retrofit2.http.GET
import retrofit2.http.Query

interface GeocodingApi {

    @GET("search")
    suspend fun searchLocation(
            @Query("name") name: String,
            @Query("count") count: Int = 100,
            @Query("language") language: String = "zh"
    ): GeocodingResponse
}