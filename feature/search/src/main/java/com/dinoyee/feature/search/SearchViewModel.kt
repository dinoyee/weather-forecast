package com.dinoyee.feature.search

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dinoyee.core.data.repository.SearchRepository
import com.dinoyee.core.data.repository.SearchRepositoryImpl
import com.dinoyee.core.model.data.SavedCity
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel(context: Context) : ViewModel() {
    private val repository: SearchRepository = SearchRepositoryImpl(context)

    private val _searchResults = MutableStateFlow<List<SavedCity>>(emptyList())
    val searchResults: StateFlow<List<SavedCity>> = _searchResults.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private var searchJob: Job? = null

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
        
        // 取消之前的搜尋任務
        searchJob?.cancel()
        
        if (query.isBlank()) {
            _searchResults.value = emptyList()
            _isLoading.value = false
            return
        }

        // 防抖：等待 500ms 後才執行搜尋
        searchJob = viewModelScope.launch {
            delay(500)
            searchLocation(query)
        }
    }

    private suspend fun searchLocation(query: String) {
        if (query.isBlank()) {
            _searchResults.value = emptyList()
            return
        }

        _isLoading.value = true
        try {
            val results = repository.searchLocation(query)
            // 只有當查詢還是相同時才更新結果
            if (_searchQuery.value == query) {
                _searchResults.value = results
            }
        } catch (e: Exception) {
            if (_searchQuery.value == query) {
                _searchResults.value = emptyList()
            }
        } finally {
            if (_searchQuery.value == query) {
                _isLoading.value = false
            }
        }
    }

    fun saveCity(city: SavedCity) {
        viewModelScope.launch {
            repository.saveCity(city)
        }
    }
}
