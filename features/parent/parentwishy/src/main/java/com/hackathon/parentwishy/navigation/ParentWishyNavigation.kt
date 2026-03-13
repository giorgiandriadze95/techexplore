package com.hackathon.parentwishy.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.hackathon.navigation.Screen
import com.hackathon.parentwishy.presentation.ParentWishyScreen

fun NavGraphBuilder.parentWishyScreen(onNavigateBack: () -> Unit) {
    composable<Screen.ParentWishy> {
        ParentWishyScreen(
            onNavigateBack = onNavigateBack
        )
    }
}