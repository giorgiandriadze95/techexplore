package com.hackathon.parenthome.presentation

interface ParentHomeContract {
    data class ParentHomeState(
        val totalBalance: String = "12.78",
        val loyaltyReward: String = "3.74",
        val cardNumber: String = "MC GOLD"
    )

    sealed interface ParentHomeEvent {
        data object OnWishyClick : ParentHomeEvent
    }

    sealed interface ParentHomeSideEffect {
        data object NavigateToWishyDetails : ParentHomeSideEffect
    }
}