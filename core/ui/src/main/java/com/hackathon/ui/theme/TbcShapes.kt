package com.hackathon.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Immutable
data class TbcShapes(
    val shape2: Shape = RoundedCornerShape(2.dp),
    val shape4: Shape = RoundedCornerShape(4.dp),
    val shape6: Shape = RoundedCornerShape(6.dp),
    val shape8: Shape = RoundedCornerShape(8.dp),
    val shape10: Shape = RoundedCornerShape(10.dp),
    val shape12: Shape = RoundedCornerShape(12.dp),
    val shape14: Shape = RoundedCornerShape(14.dp),
    val shape16: Shape = RoundedCornerShape(16.dp),
    val shape18: Shape = RoundedCornerShape(18.dp),
    val shape20: Shape = RoundedCornerShape(20.dp),
    val shape22: Shape = RoundedCornerShape(22.dp),
    val shape24: Shape = RoundedCornerShape(24.dp),
    val shape26: Shape = RoundedCornerShape(26.dp),
    val shape28: Shape = RoundedCornerShape(28.dp),
    val shape30: Shape = RoundedCornerShape(30.dp)
)

val LocalTbcShapes = staticCompositionLocalOf { TbcShapes() }