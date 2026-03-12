package com.hackathon.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import com.hackathon.ui.color.LightTbcColors
import com.hackathon.ui.color.TbcColors
import com.hackathon.ui.typography.TbcTypography
import com.hackathon.ui.typography.LocalTbcTypography

private val LocalTbcColors = staticCompositionLocalOf { LightTbcColors }

object TbcTheme {
    val colors: TbcColors
        @Composable
        @ReadOnlyComposable
        get() = LocalTbcColors.current

    val typography: TbcTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalTbcTypography.current

    val spacing: TbcSpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalTbcSpacing.current

    val shapes: TbcShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalTbcShapes.current

    val icons: TbcIcons = TbcIcons
}

@Composable
fun TbcTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalTbcColors provides LightTbcColors,
        LocalTbcTypography provides TbcTypography(),
        LocalTbcSpacing provides TbcSpacing(),
        LocalTbcShapes provides TbcShapes()
    ) {
        content()
    }
}