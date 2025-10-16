package com.egor.qrgen

import android.graphics.Color

data class QrSettings(
    val qrColor: Int = Color.BLACK,
    val backgroundColor: Int = Color.WHITE
    // Убираем size
)

val presetColors = listOf(
    Color.BLACK to "Black",
    Color.BLUE to "Blue",
    Color.RED to "Red",
    Color.GREEN to "Green"
)

val backgroundColors = listOf(
    Color.WHITE to "White",
    Color.LTGRAY to "Gray",
    Color.YELLOW to "Yellow"
)