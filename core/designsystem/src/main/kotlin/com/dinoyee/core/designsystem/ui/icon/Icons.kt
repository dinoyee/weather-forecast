package com.dinoyee.core.designsystem.ui.icon

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.filled.*

object Icons {

    val WbSunny = Icons.Filled.WbSunny
    val WbCloudy = Icons.Filled.WbCloudy
    val Cloud = Icons.Filled.Cloud
    val Grain = Icons.Filled.Grain
    val AcUnit = Icons.Filled.AcUnit
    val Opacity = Icons.Filled.Opacity
    val WaterDrop = Icons.Filled.WaterDrop
    val Thunderstorm = Icons.Filled.Thunderstorm
    val HelpOutline = Icons.AutoMirrored.Filled.HelpOutline
    val LocationCity = Icons.Filled.LocationCity

    fun weatherIcon(code: Int) = when (code) {
        0 -> WbSunny
        1, 2 -> WbCloudy
        3 -> Cloud
        in 45..48 -> Cloud
        in 51..55 -> Grain
        in 56..57 -> AcUnit
        in 61..63 -> Opacity
        65 -> WaterDrop
        in 66..67 -> AcUnit
        in 71..77 -> AcUnit
        in 80..82 -> Grain
        in 85..86 -> AcUnit
        in 95..99 -> Thunderstorm
        else -> HelpOutline
    }
}