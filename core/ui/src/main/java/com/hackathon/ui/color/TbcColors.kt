package com.hackathon.ui.color

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class TbcColors(
    val loginBackground: Color,
    val loginLogo: Color,
    val loginCardBackground: Color,
    val loginCardTitle: Color,
    val loginCardSubtitle: Color,
    val loginFieldTitle: Color,
    val loginFieldBackground: Color,
    val loginFieldStroke: Color,
    val loginFieldIcon: Color,
    val loginFieldHint: Color,
    val loginButtonBackground: Color,
    val loginButtonText: Color,
    val error: Color
)

val LightTbcColors = TbcColors(
    loginBackground = Color(0xFF03C6FF),
    loginLogo = Color(0xFFFFFFFF),
    loginCardBackground = Color(0xFFFFFFFF),
    loginCardTitle = Color(0xFF03C6FF),
    loginCardSubtitle = Color(0xFF03C6FF),
    loginFieldTitle = Color(0xFF424242),
    loginFieldBackground = Color(0xFFF5F5F5),
    loginFieldStroke = Color(0xFFE0E0E0),
    loginFieldIcon = Color(0xFF9E9E9E),
    loginFieldHint = Color(0xFF757575),
    loginButtonBackground = Color(0xFF03C6FF),
    loginButtonText = Color(0xFFFFFFFF),
    error = Color(0xFFFF0000)
)