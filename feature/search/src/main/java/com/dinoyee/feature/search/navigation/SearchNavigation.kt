package com.dinoyee.feature.search.navigation

import android.content.Context
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.dinoyee.feature.search.SearchRoute
import kotlinx.serialization.Serializable

@Serializable
object SearchRoute

fun NavController.navigateToSearch(navOptions: NavOptions?) =
    navigate(route = SearchRoute, navOptions)

fun NavGraphBuilder.searchScreen(
    context: Context,
    onHomeClick: () -> Unit
) {
    composable<SearchRoute> {
        SearchRoute(
            context = context,
            onHomeClick = onHomeClick
        )
    }
}