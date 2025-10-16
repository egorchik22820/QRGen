package com.egor.qrgen.ui.screens.settings

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SettingsViewModel : ViewModel() {
    var qrSettings by mutableStateOf(com.egor.qrgen.QrSettings())
}