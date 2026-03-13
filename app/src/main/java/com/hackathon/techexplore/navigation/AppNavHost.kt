package com.hackathon.techexplore.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.hackathon.login.navigation.loginScreen
import com.hackathon.navigation.Screen
import com.hackathon.parenthome.navigation.parentHomeScreen
import com.hackathon.parentwishy.navigation.parentWishyScreen
import com.hackathon.ui.theme.TbcTheme

@Composable
fun AppNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login,
        modifier = modifier
    ) {
        loginScreen(
            onNavigateToParent = {
                navController.navigate(Screen.ParentHome) {
                    popUpTo(Screen.Login) { inclusive = true }
                }
            },
            onNavigateToChild = {
                navController.navigate(Screen.ChildHome) {
                    popUpTo(Screen.Login) { inclusive = true }
                }
            }
        )

        parentHomeScreen(
            onNavigateToWishy = {
                navController.navigate(Screen.ParentWishy)
            }
        )

        parentWishyScreen(
            onNavigateBack = {
                navController.popBackStack()
            }
        )

        composable<Screen.ChildHome> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Child Home Screen", style = TbcTheme.typography.title)
            }
        }
    }
}