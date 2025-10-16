package com.egor.qrgen.ui.screens.generation

import android.content.Context
import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun GenerationScreen(
    viewModel: GenerationViewModel,
    onNavigateToHistory: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "QR Generator",
                style = MaterialTheme.typography.headlineMedium
            )
            Row {
                Button(onClick = onNavigateToSettings) {
                    Text("Settings")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = onNavigateToHistory) {
                    Text("History")
                }
            }
        }

        // Input field
        OutlinedTextField(
            value = viewModel.inputText,
            onValueChange = { viewModel.inputText = it },
            label = { Text("Enter text or URL") },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("https://example.com") }
        )

        // Action buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { viewModel.generateQrCode() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Generate QR Code")
            }

            Button(
                onClick = { viewModel.clearAll() },
                modifier = Modifier.weight(1f)
            ) {
                Text("Clear")
            }
        }

        // Message
        if (viewModel.message.isNotEmpty()) {
            Text(
                viewModel.message,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // QR Code display
        if (viewModel.qrBitmap != null) {
            QrCodeCard(
                bitmap = viewModel.qrBitmap!!,
                onSave = { viewModel.saveToGallery(context) }
            )
        } else {
            PlaceholderCard()
        }
    }
}

@Composable
fun QrCodeCard(bitmap: Bitmap, onSave: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Image(
            bitmap = bitmap.asImageBitmap(),
            contentDescription = "QR Code",
            modifier = Modifier.size(250.dp)
        )

        Button(
            onClick = onSave,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Save to Gallery")
        }
    }
}

@Composable
fun PlaceholderCard() {
    Box(
        modifier = Modifier
            .size(250.dp)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Text("QR code will appear here")
    }
}