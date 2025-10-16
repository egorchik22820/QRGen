package com.egor.qrgen.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun QRGenTheme(content: @Composable () -> Unit) {
    MaterialTheme(content = content)
}