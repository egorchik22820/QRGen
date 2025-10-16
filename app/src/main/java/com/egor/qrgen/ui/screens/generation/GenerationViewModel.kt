package com.egor.qrgen.ui.screens.generation

import android.content.Context
import android.graphics.Bitmap
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.egor.qrgen.data.repository.QrHistoryRepository
import com.egor.qrgen.utils.FileUtils
import com.egor.qrgen.utils.QrGenerator
import kotlinx.coroutines.launch

class GenerationViewModel(
    private val repository: QrHistoryRepository
) : ViewModel() {

    var inputText by mutableStateOf("")
    var qrBitmap by mutableStateOf<Bitmap?>(null)
    var message by mutableStateOf("")
    var qrSettings by mutableStateOf(com.egor.qrgen.QrSettings())

    var isLoadingFromHistory by mutableStateOf(false)

    fun generateQrCode() {
        if (inputText.isNotEmpty()) {
            qrBitmap = QrGenerator.generateQRCode(inputText, qrSettings)
            if (qrBitmap != null) {
                message = "✅ QR code created!"
                // Сохраняем в историю только если НЕ загружаем из истории
                if (!isLoadingFromHistory) {
                    saveToHistory()
                } else {
                    // Сбрасываем флаг после первого использования
                    isLoadingFromHistory = false
                }
            } else {
                message = "❌ Generation error"
            }
        } else {
            message = "📝 Enter text first"
        }
    }

    fun clearAll() {
        inputText = ""
        qrBitmap = null
        message = ""
    }

    fun saveToGallery(context: Context) {
        qrBitmap?.let { bitmap ->
            val result = FileUtils.saveBitmapToGallery(context, bitmap)
            message = result
        }
    }

    private fun saveToHistory() {
        viewModelScope.launch {
            repository.addToHistory(
                content = inputText,
                qrColor = qrSettings.qrColor,
                backgroundColor = qrSettings.backgroundColor
                // Убираем size
            )
        }
    }

    companion object {
        fun provideFactory(repository: QrHistoryRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return GenerationViewModel(repository) as T
                }
            }
        }
    }
}