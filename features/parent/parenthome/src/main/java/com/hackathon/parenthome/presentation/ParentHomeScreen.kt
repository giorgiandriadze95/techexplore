package com.hackathon.parenthome.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.hackathon.parenthome.presentation.ParentHomeContract.ParentHomeEvent
import com.hackathon.parenthome.presentation.ParentHomeContract.ParentHomeSideEffect
import com.hackathon.parenthome.presentation.ParentHomeContract.ParentHomeState
import com.hackathon.ui.theme.TbcTheme

@Composable
fun ParentHomeScreen(
    viewModel: ParentHomeViewModel = hiltViewModel(),
    onNavigateToDetails: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {
                is ParentHomeSideEffect.NavigateToWishyDetails -> onNavigateToDetails()
            }
        }
    }

    ParentHomeContent(
        state = state,
        onEvent = viewModel::onEvent
    )
}

@Composable
private fun ParentHomeContent(
    state: ParentHomeState,
    onEvent: (ParentHomeEvent) -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .testTag("screen_parent_home")
    ) {

    }
}

@Preview(showSystemUi = true)
@Composable
fun ParentHomeScreenPreview() {
    TbcTheme {
        ParentHomeContent(
            state = ParentHomeState(),
            onEvent = {}
        )
    }
}