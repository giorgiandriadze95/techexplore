package com.hackathon.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.hackathon.ui.theme.TbcTheme

@Composable
fun TbcTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    leadingIcon: Int,
    modifier: Modifier = Modifier,
    isPasswordField: Boolean = false,
    isPasswordVisible: Boolean = false,
    onPasswordVisibilityClick: () -> Unit = {},
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    isError: Boolean = false,
    errorMessage: String? = null
) {
    val colors = TbcTheme.colors
    val spacing = TbcTheme.spacing
    val typography = TbcTheme.typography
    val shapes = TbcTheme.shapes

    val borderColor = if (isError) colors.error else colors.loginFieldStroke

    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = label,
            style = typography.subtitle,
            color = colors.loginFieldTitle,
            modifier = Modifier.padding(bottom = spacing.spacing8)
        )

        // IMPORTANT: testTag must be on the editable node -> BasicTextField
        BasicTextField(
            modifier = modifier.fillMaxWidth(),
            value = value,
            onValueChange = onValueChange,
            textStyle = typography.hint.copy(color = colors.loginFieldTitle),
            visualTransformation = visualTransformation,
            keyboardOptions = keyboardOptions,
            cursorBrush = SolidColor(colors.loginFieldHint),
            decorationBox = { innerTextField ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .background(
                            color = colors.loginFieldBackground,
                            shape = shapes.shape8
                        )
                        .border(
                            width = 1.dp,
                            color = borderColor,
                            shape = shapes.shape8
                        )
                        .padding(horizontal = spacing.spacing16),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(id = leadingIcon),
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(colors.loginFieldIcon),
                        modifier = Modifier.size(18.dp)
                    )

                    Spacer(modifier = Modifier.width(spacing.spacing12))

                    Box(modifier = Modifier.weight(1f)) {
                        if (value.isEmpty()) {
                            Text(
                                text = placeholder,
                                style = typography.hint,
                                color = colors.loginFieldHint
                            )
                        }
                        innerTextField()
                    }

                    if (isPasswordField) {
                        Image(
                            painter = painterResource(
                                id = if (isPasswordVisible) TbcTheme.icons.Visibility
                                else TbcTheme.icons.Password
                            ),
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(colors.loginFieldIcon),
                            modifier = Modifier
                                .size(18.dp)
                                .clickable { onPasswordVisibilityClick() }
                        )
                    }
                }
            }
        )

        if (isError && errorMessage != null) {
            Text(
                text = errorMessage,
                style = typography.subtitle,
                color = colors.error,
                modifier = Modifier.padding(top = spacing.spacing4, start = spacing.spacing4)
            )
        }
    }
}