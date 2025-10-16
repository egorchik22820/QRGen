package com.egor.qrgen.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.egor.qrgen.data.database.QrDatabase
import com.egor.qrgen.data.repository.QrHistoryRepository
import com.egor.qrgen.ui.screens.generation.GenerationScreen
import com.egor.qrgen.ui.screens.generation.GenerationViewModel
import com.egor.qrgen.ui.screens.history.HistoryScreen
import com.egor.qrgen.ui.screens.history.HistoryViewModel
import com.egor.qrgen.ui.screens.settings.SettingsScreen
import com.egor.qrgen.ui.screens.settings.SettingsViewModel
import com.egor.qrgen.ui.theme.QRGenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QRGenTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppContent()
                }
            }
        }
    }
}

@Composable
fun AppContent() {
    var currentScreen by remember { mutableStateOf("generation") }
    val context = LocalContext.current

    val database = remember { QrDatabase.getInstance(context) }
    val repository = remember { QrHistoryRepository(database.qrHistoryDao()) }
    val settingsViewModel: SettingsViewModel = viewModel()

    // Переменная для хранения выбранного QR из истории
    var selectedQrFromHistory by remember { mutableStateOf<com.egor.qrgen.data.model.QrHistoryItem?>(null) }
    // Флаг чтобы отслеживать, что мы загружаем из истории (не сохранять снова)
    var isLoadingFromHistory by remember { mutableStateOf(false) }

    when (currentScreen) {
        "generation" -> {
            val viewModel: GenerationViewModel = viewModel(
                factory = GenerationViewModel.provideFactory(repository)
            )
            viewModel.qrSettings = settingsViewModel.qrSettings

            // Если есть выбранный QR из истории, устанавливаем все настройки
            selectedQrFromHistory?.let { historyItem ->
                viewModel.inputText = historyItem.content
                viewModel.qrSettings = com.egor.qrgen.QrSettings(
                    qrColor = historyItem.qrColor,
                    backgroundColor = historyItem.backgroundColor
                )
                viewModel.generateQrCode() // автоматически генерируем QR

                // Устанавливаем флаг что загружаем из истории
                isLoadingFromHistory = true
                selectedQrFromHistory = null // сбрасываем после установки
            }

            GenerationScreen(
                viewModel = viewModel,
                onNavigateToHistory = {
                    isLoadingFromHistory = false // сбрасываем флаг при переходе в историю
                    currentScreen = "history"
                },
                onNavigateToSettings = {
                    isLoadingFromHistory = false // сбрасываем флаг при переходе в настройки
                    currentScreen = "settings"
                }
            )
        }
        "history" -> {
            val viewModel: HistoryViewModel = viewModel(
                factory = HistoryViewModel.provideFactory(repository)
            )
            HistoryScreen(
                viewModel = viewModel,
                onNavigateBack = {
                    isLoadingFromHistory = false // сбрасываем флаг при возврате
                    currentScreen = "generation"
                },
                onItemClick = { historyItem ->
                    // Сохраняем весь выбранный QR и возвращаемся на генерацию
                    selectedQrFromHistory = historyItem
                    currentScreen = "generation"
                }
            )
        }
        "settings" -> {
            SettingsScreen(
                viewModel = settingsViewModel,
                onNavigateBack = {
                    isLoadingFromHistory = false // сбрасываем флаг при возврате
                    currentScreen = "generation"
                }
            )
        }
    }
}