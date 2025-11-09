package com.dinoyee.core.network.retrofit

import com.dinoyee.core.network.NetworkDataSource
import com.dinoyee.core.network.api.GeocodingApi
import com.dinoyee.core.network.api.WeatherApi
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitNetwork: NetworkDataSource {

    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = false
        isLenient = true
    }

    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()

    private fun retrofit(baseUrl: String): Retrofit {
        val contentType = "application/json".toMediaType()
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()
    }

    private val weatherApi: WeatherApi by lazy {
        retrofit("https://api.open-meteo.com/v1/").create(WeatherApi::class.java)
    }

    private val geocodingApi: GeocodingApi by lazy {
        retrofit("https://geocoding-api.open-meteo.com/v1/").create(GeocodingApi::class.java)
    }

    override suspend fun getWeather(
        lat: Double,
        lon: Double
    ) = weatherApi.getWeather(latitude = lat, longitude = lon)

    override suspend fun searchLocation(
        name: String
    ) = geocodingApi.searchLocation(name = name)
}