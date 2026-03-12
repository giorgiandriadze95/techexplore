package com.hackathon.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.hackathon.ui.theme.TbcTheme

@Composable
fun TbcButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val colors = TbcTheme.colors
    val typography = TbcTheme.typography
    val shapes = TbcTheme.shapes
    val spacing = TbcTheme.spacing

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(shapes.shape16)
            .background(
                color = if (enabled) colors.loginButtonBackground else colors.loginFieldStroke
            )
            .clickable(enabled = enabled) { onClick() }
        .padding(horizontal = spacing.spacing12),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            style = typography.button,
            color = colors.loginButtonText
        )
    }
}