package com.hackathon.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.hackathon.ui.theme.TbcTheme

@Composable
fun TbcCard(
    modifier: Modifier = Modifier,
    horizontalAlignment: Alignment.Horizontal = Alignment.CenterHorizontally,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(TbcTheme.shapes.shape12)
            .background(TbcTheme.colors.loginCardBackground)
            .padding(TbcTheme.spacing.spacing20),
        horizontalAlignment = horizontalAlignment,
        content = content
    )
}