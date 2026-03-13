package com.hackathon.login.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.hackathon.login.R
import com.hackathon.login.presentation.LoginContract.LoginEvent
import com.hackathon.login.presentation.LoginContract.LoginSideEffect
import com.hackathon.login.presentation.LoginContract.LoginState
import com.hackathon.ui.component.TbcButton
import com.hackathon.ui.component.TbcCard
import com.hackathon.ui.component.TbcTextField
import com.hackathon.ui.theme.TbcTheme


object LoginTestTags {
    const val Screen = "login_screen"
    const val EmailField = "login_email_field"
    const val PasswordField = "login_password_field"
    const val LoginButton = "login_button"
}

@Composable
fun LoginScreen(
    viewModel: LoginViewModel = hiltViewModel(),
    onNavigateToParent: () -> Unit,
    onNavigateToChild: () -> Unit,
    onRegisterClick: () -> Unit,
    onForgotPasswordClick: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.sideEffect.collect { effect ->
            when (effect) {
                is LoginSideEffect.NavigateToParentDashboard -> onNavigateToParent()
                is LoginSideEffect.NavigateToChildDashboard -> onNavigateToChild()
                is LoginSideEffect.ShowError -> { }
            }
        }
    }

    LoginContent(
        state = state,
        onEvent = viewModel::onEvent,
        onRegisterClick = onRegisterClick,
        onForgotPasswordClick = onForgotPasswordClick
    )
}

@Composable
private fun LoginContent(
    state: LoginState,
    onEvent: (LoginEvent) -> Unit,
    onRegisterClick: () -> Unit,
    onForgotPasswordClick: () -> Unit,
) {
    val colors = TbcTheme.colors
    val spacing = TbcTheme.spacing
    val typography = TbcTheme.typography
    val icons = TbcTheme.icons

    Box(
        modifier = Modifier
            .fillMaxSize()
            .testTag(LoginTestTags.Screen)
            .background(colors.loginBackground)
            .imePadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = spacing.spacing30)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(spacing.spacing60))

            Image(
                painter = painterResource(id = icons.Logo),
                contentDescription = null,
                modifier = Modifier.size(120.dp)
            )

            Spacer(modifier = Modifier.height(spacing.spacing40))

            TbcCard {
                Text(
                    text = stringResource(id = R.string.login_title),
                    style = typography.title,
                    color = colors.loginCardTitle,
                    modifier = Modifier.padding(bottom = spacing.spacing32)
                )

                TbcTextField(
                    value = state.email,
                    onValueChange = { onEvent(LoginEvent.OnEmailChanged(it)) },
                    label = stringResource(id = R.string.login_email_label),
                    placeholder = stringResource(id = R.string.login_email_label),
                    leadingIcon = icons.Email,
                    isError = state.emailError != null,
                    errorMessage = state.emailError?.let { stringResource(id = it) },
                    modifier = Modifier.testTag(LoginTestTags.EmailField)
                )

                Spacer(modifier = Modifier.height(spacing.spacing24))

                TbcTextField(
                    value = state.password,
                    onValueChange = { onEvent(LoginEvent.OnPasswordChanged(it)) },
                    label = stringResource(id = R.string.login_password_label),
                    placeholder = stringResource(id = R.string.login_password_hint),
                    leadingIcon = icons.Password,
                    isPasswordField = true,
                    isPasswordVisible = state.isPasswordVisible,
                    onPasswordVisibilityClick = { onEvent(LoginEvent.OnPasswordToggle) },
                    visualTransformation = if (state.isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    isError = state.passwordError != null,
                    errorMessage = state.passwordError?.let { stringResource(id = it) },
                    modifier = Modifier.testTag(LoginTestTags.PasswordField)
                )

                Spacer(modifier = Modifier.height(spacing.spacing16))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(id = R.string.login_signup_text),
                        style = typography.subtitle,
                        color = colors.loginCardSubtitle,
                        modifier = Modifier.clickable {
                            onEvent(LoginEvent.OnRegisterClick)
                            onRegisterClick()
                        }
                    )
                    Text(
                        text = stringResource(id = R.string.login_password_reset_text),
                        style = typography.subtitle,
                        color = colors.loginCardSubtitle,
                        modifier = Modifier.clickable {
                            onEvent(LoginEvent.OnForgotPasswordClick)
                            onForgotPasswordClick()
                        }
                    )
                }

                Spacer(modifier = Modifier.height(spacing.spacing48))

                TbcButton(
                    text = stringResource(id = R.string.login_button_text),
                    onClick = { onEvent(LoginEvent.OnLoginClicked) },
                    enabled = !state.isLoading,
                    modifier = Modifier.testTag(LoginTestTags.LoginButton)
                )
            }

            Spacer(modifier = Modifier.height(spacing.spacing32))
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    TbcTheme {
        LoginContent(
            state = LoginState(),
            onEvent = {},
            onRegisterClick = {},
            onForgotPasswordClick = {}
        )
    }
}