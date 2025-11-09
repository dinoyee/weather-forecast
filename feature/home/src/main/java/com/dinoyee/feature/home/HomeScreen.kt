package com.dinoyee.feature.home

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dinoyee.core.designsystem.ui.icon.Icons
import com.dinoyee.core.model.data.WeatherInfo
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
internal fun HomeRoute(
    context: Context,
    onSearchClick: () -> Unit
) {
    HomeScreen(
        context = context,
        onSearchClick = onSearchClick
    )
}

@Composable
internal fun HomeScreen(
    context: Context,
    onSearchClick: () -> Unit
) {
    val viewModel = remember { HomeViewModel(context) }
    val weatherList by viewModel.weatherList.collectAsState()
    if (weatherList.isEmpty()) {
        Box(
            Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Loading... 🌤️")
        }
        return
    }

    val listState = rememberLazyListState()
    val flingBehavior = rememberSnapFlingBehavior(listState)
    val windowInfo = LocalWindowInfo.current
    val screenWidth: Dp = with(LocalDensity.current) {
        windowInfo.containerSize.width.toDp()
    }

    // ✅ 用 derivedStateOf 追蹤目前顯示的頁面索引
    val currentIndex by remember {
        derivedStateOf { listState.firstVisibleItemIndex }
    }

    Scaffold (
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onSearchClick()
                }
            ) {
                Icon(Icons.LocationCity, contentDescription = "LocationCity")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // LazyRow：左右滑動城市
            LazyRow(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                state = listState,
                flingBehavior = flingBehavior,
                horizontalArrangement = Arrangement.Center
            ) {
                items(weatherList) { weather ->
                    Box(
                        modifier = Modifier
                            .width(screenWidth)
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        WeatherCityPage(weather)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            PageIndicator(
                total = weatherList.size,
                currentIndex = currentIndex
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun WeatherCityPage(weather: WeatherInfo) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        // 上方卡片：當前天氣
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(weather.name, fontSize = 30.sp)
                Icon(
                    imageVector = Icons.weatherIcon(weather.weatherCode),
                    modifier = Modifier.size(45.dp),
                    contentDescription = weather.weatherCode.toString(),
                )
                Text("${weather.temperature2m}°C", fontSize = 30.sp)
                Text(weather.daily.firstOrNull()?.time ?: "未知")
                Text("最高溫 ${weather.temperature2mMax}°C / 最低溫 ${weather.temperature2mMin}°C")
            }
        }

        // 下方卡片：未來天氣
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("未來預報", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                weather.daily.forEach { day ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(getDayOfWeek(day.time))
                        Icon(
                            imageVector = Icons.weatherIcon(day.weatherCode),
                            modifier = Modifier.size(25.dp),
                            contentDescription = day.weatherCode.toString(),
                        )
                        Text("最高溫 ${day.temperature2mMax}°C / 最低溫 ${day.temperature2mMin}°C")
                    }
                }
            }
        }
    }
}

@Composable
fun PageIndicator(
    total: Int,
    currentIndex: Int,
    modifier: Modifier = Modifier,
) {
    val dotSize = 8.dp
    val dotSpacing = 8.dp

    Row(
        horizontalArrangement = Arrangement.spacedBy(dotSpacing),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .wrapContentWidth()
            .padding(vertical = 8.dp)
    ) {
        repeat(total) { index ->
            val isSelected = index == currentIndex
            Box(
                modifier = Modifier
                    .size(if (isSelected) 10.dp else dotSize)
                    .clip(CircleShape)
                    .background(
                        if (isSelected)
                            MaterialTheme.colorScheme.primary
                        else
                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                    )
            )
        }
    }
}

fun getDayOfWeek(dateString: String): String {
    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    val date = LocalDate.parse(dateString, formatter)
    val dayOfWeek = date.dayOfWeek // e.g. DayOfWeek.SUNDAY
    return when (dayOfWeek) {
        DayOfWeek.MONDAY -> "週一"
        DayOfWeek.TUESDAY -> "週二"
        DayOfWeek.WEDNESDAY -> "週三"
        DayOfWeek.THURSDAY -> "週四"
        DayOfWeek.FRIDAY -> "週五"
        DayOfWeek.SATURDAY -> "週六"
        DayOfWeek.SUNDAY -> "週日"
    }
}