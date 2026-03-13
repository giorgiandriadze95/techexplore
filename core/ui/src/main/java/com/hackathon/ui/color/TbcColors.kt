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
    val error: Color,
    val primaryContainer: Color,
    val homeBackground: Color,
    val homeIconPencil: Color,
    val homeIconCard: Color,
    val progress: Color,
    val review: Color,
    val request: Color,
    val done: Color,
    val coin: Color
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
    error = Color(0xFFFF0000),
    primaryContainer = Color(0xFF1C1C1E),
    homeBackground = Color(0xFF062244),
    homeIconPencil = Color(0xFF0093FF),
    homeIconCard = Color(0xFF4F3FE0),
    progress = Color(0xFF00A3FF),
    review = Color(0xFFFF9800),
    request = Color(0xFFE91E63),
    done = Color(0xFF4CAF50),
    coin = Color(0xFFFF9800),
)