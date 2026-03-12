package com.hackathon.parenthome.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.hackathon.navigation.Screen
import com.hackathon.parenthome.presentation.ParentHomeScreen

fun NavGraphBuilder.parentHomeScreen(
    onNavigateToDetails: () -> Unit
) {
    composable<Screen.ParentHome> {
        ParentHomeScreen(
            onNavigateToDetails = onNavigateToDetails
        )
    }
}