package com.dinoyee.feature.home

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dinoyee.core.data.repository.HomeRepository
import com.dinoyee.core.data.repository.HomeRepositoryImpl
import com.dinoyee.core.model.data.WeatherInfo
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(context: Context): ViewModel() {
    private val repository: HomeRepository = HomeRepositoryImpl(
        context = context,
    )
    val weatherList: StateFlow<List<WeatherInfo>> = repository.observeCitiesWeather()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())
}