package com.dinoyee.feature.home.navigation

import android.content.Context
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.dinoyee.feature.home.HomeRoute

import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

fun NavController.navigateToHome(navOptions: NavOptions?) =
    navigate(route = HomeRoute, navOptions)

fun NavGraphBuilder.homeScreen(
    context: Context,
    onSearchClick: () -> Unit
) {
    composable<HomeRoute> {
        HomeRoute(
            context = context,
            onSearchClick = onSearchClick
        )
    }
}