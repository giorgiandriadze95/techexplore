package com.hackathon.navigation

import kotlinx.serialization.Serializable

sealed class Screen {
    @Serializable object Login : Screen()
    @Serializable object ParentHome : Screen()
    @Serializable object ChildHome : Screen()
    @Serializable object ParentWishy : Screen()
}