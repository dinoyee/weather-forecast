package com.dinoyee.feature.search

import android.content.Context
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dinoyee.core.model.data.SavedCity

@Composable
internal fun SearchRoute(
    context: Context,
    onHomeClick: () -> Unit
) {
    SearchScreen(
        context = context,
        onHomeClick = onHomeClick
    )
}

@Composable
internal fun SearchScreen(
    context: Context,
    onHomeClick: () -> Unit
) {
    val viewModel = remember { SearchViewModel(context) }
    val searchQuery by viewModel.searchQuery.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // 搜尋框
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { query ->
                    viewModel.updateSearchQuery(query)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                label = { Text("搜尋城市") },
                placeholder = { Text("輸入城市名稱...") },
                singleLine = true
            )

            // 結果列表
            when {
                isLoading -> {
                    Text(
                        text = "載入中...",
                        modifier = Modifier.padding(16.dp)
                    )
                }
                searchQuery.isBlank() -> {
                    Text(
                        text = "請輸入城市名稱進行搜尋",
                        modifier = Modifier.padding(16.dp)
                    )
                }
                searchResults.isEmpty() -> {
                    Text(
                        text = "未找到結果",
                        modifier = Modifier.padding(16.dp)
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(searchResults) { city ->
                            LocationItem(
                                city = city,
                                onClick = {
                                    viewModel.saveCity(city)
                                    onHomeClick()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LocationItem(
    city: SavedCity,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = city.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "經度: ${city.longitude}, 緯度: ${city.latitude}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}