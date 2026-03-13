package com.hackathon.parenthome.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.hackathon.parenthome.presentation.ParentHomeContract.ParentHomeEvent
import com.hackathon.parenthome.presentation.ParentHomeContract.ParentHomeSideEffect
import com.hackathon.parenthome.presentation.ParentHomeContract.ParentHomeState
import com.hackathon.ui.component.PrimaryContainer
import com.hackathon.ui.theme.TbcTheme
import androidx.compose.ui.res.stringResource
import com.hackathon.parenthome.R

@Composable
fun ParentHomeScreen(
    viewModel: ParentHomeViewModel = hiltViewModel(),
    onNavigateToWishyDetails: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {
                is ParentHomeSideEffect.NavigateToWishyDetails -> onNavigateToWishyDetails()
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
    val colors = TbcTheme.colors
    val spacing = TbcTheme.spacing
    val typography = TbcTheme.typography
    val icons = TbcTheme.icons

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.homeBackground)
            .padding(horizontal = spacing.spacing20)
            .verticalScroll(rememberScrollState())
            .testTag("parent_home_screen")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = spacing.spacing24),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = icons.Menu),
                contentDescription = null,
                tint = colors.loginCardBackground,
                modifier = Modifier.size(24.dp)
            )
            Image(
                painter = painterResource(id = icons.Logo),
                contentDescription = null,
                modifier = Modifier.height(24.dp)
            )
            Icon(
                painter = painterResource(id = icons.Qr),
                contentDescription = null,
                tint = colors.loginCardBackground,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.height(spacing.spacing16))

        PrimaryContainer {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = stringResource(R.string.total_available),
                        style = typography.subtitle,
                        color = colors.loginCardBackground
                    )
                    Text(
                        text = stringResource(R.string.balance),
                        style = typography.title,
                        color = colors.loginCardBackground
                    )
                }
                Row {
                    Icon(
                        painter = painterResource(id = icons.Pencil),
                        contentDescription = null,
                        tint = colors.homeIconPencil,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(spacing.spacing16))
                    Icon(
                        painter = painterResource(id = icons.VisibilityParent),
                        contentDescription = null,
                        tint = colors.homeIconPencil,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(spacing.spacing32))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = icons.Card),
                    contentDescription = null,
                    modifier = Modifier.size(36.dp),
                    tint = colors.homeIconCard
                )
                Spacer(modifier = Modifier.width(spacing.spacing12))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.card),
                        style = typography.subtitle,
                        color = colors.loginCardBackground
                    )
                    Text(
                        text = stringResource(R.string.mc_gold),
                        style = typography.subtitle,
                        color = colors.loginFieldHint
                    )
                }
                Text(
                    text = stringResource(R.string.balance),
                    style = typography.button,
                    color = colors.loginCardBackground
                )
            }
        }

        Spacer(modifier = Modifier.height(spacing.spacing16))

        PrimaryContainer(
            onClick = { onEvent(ParentHomeEvent.OnWishyClick) }
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(colors.loginFieldTitle, TbcTheme.shapes.shape8),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = icons.Wishy),
                        contentDescription = null,
                        tint = colors.homeIconPencil,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.width(spacing.spacing12))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.wishy),
                        style = typography.title,
                        color = colors.loginCardBackground
                    )

                    Text(
                        text = stringResource(R.string.create_tasks),
                        style = typography.subtitle,
                        color = colors.loginFieldIcon
                    )
                }

                Icon(
                    painter = painterResource(id = icons.Done),
                    contentDescription = null,
                    tint = colors.homeIconPencil
                )
            }
        }

        Spacer(modifier = Modifier.height(spacing.spacing16))

        PrimaryContainer {
            Text(
                text = stringResource(R.string.loyalty_reward),
                style = typography.button,
                color = colors.loginCardBackground
            )
            Spacer(modifier = Modifier.height(spacing.spacing16))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(id = icons.Handshake),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = colors.loginFieldIcon
                )
                Spacer(modifier = Modifier.width(spacing.spacing12))
                Text(
                    text = stringResource(R.string.earned_amount),
                    style = typography.subtitle,
                    modifier = Modifier.weight(1f),
                    color = colors.loginCardBackground
                )
                Text(
                    text = stringResource(R.string.loyalty_balance),
                    style = typography.subtitle,
                    color = colors.loginCardBackground
                )
            }
        }
    }
}

@Preview(showSystemUi = true, name = "Parent Home Light")
@Composable
fun ParentHomeScreenPreview() {
    TbcTheme {
        ParentHomeContent(
            state = ParentHomeState(),
            onEvent = {}
        )
    }
}