package com.dinoyee.weatherforecast.navigation

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.dinoyee.feature.home.navigation.HomeRoute
import com.dinoyee.feature.home.navigation.homeScreen
import com.dinoyee.feature.home.navigation.navigateToHome
import com.dinoyee.feature.search.navigation.navigateToSearch
import com.dinoyee.feature.search.navigation.searchScreen

@Composable
fun AppNavHost(context: Context) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {
        homeScreen(
            context = context,
            onSearchClick = { navController.navigateToSearch(null) }
        )
        searchScreen(
            context = context,
            onHomeClick = { navController.navigateToHome(null) }
        )
    }
}