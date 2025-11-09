package com.dinoyee.weatherforecast

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.dinoyee.core.designsystem.ui.theme.WeatherForecastTheme
import com.dinoyee.weatherforecast.navigation.AppNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherForecastTheme {
                AppNavHost(context = applicationContext)
            }
        }
    }
}
