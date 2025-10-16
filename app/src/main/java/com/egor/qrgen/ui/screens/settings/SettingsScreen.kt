package com.egor.qrgen.ui.screens.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.egor.qrgen.presetColors
import com.egor.qrgen.backgroundColors

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onNavigateBack: () -> Unit
) {
    val qrSettings = viewModel.qrSettings

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "🎨 QR Code Settings",
                style = MaterialTheme.typography.headlineMedium
            )

            Button(onClick = onNavigateBack) {
                Text("Back")
            }
        }

        // Color settings
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    "QR Code Color",
                    style = MaterialTheme.typography.titleMedium
                )

                presetColors.forEach { (color, name) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (color == qrSettings.qrColor),
                                onClick = {
                                    viewModel.qrSettings = qrSettings.copy(qrColor = color)
                                }
                            )
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .background(Color(color))
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(name)
                        if (color == qrSettings.qrColor) {
                            Spacer(modifier = Modifier.weight(1f))
                            Text("✓")
                        }
                    }
                }
            }
        }

        // Background color settings
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    "Background Color",
                    style = MaterialTheme.typography.titleMedium
                )

                backgroundColors.forEach { (color, name) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (color == qrSettings.backgroundColor),
                                onClick = {
                                    viewModel.qrSettings = qrSettings.copy(backgroundColor = color)
                                }
                            )
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .background(Color(color))
                                .border(1.dp, Color.Gray)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(name)
                        if (color == qrSettings.backgroundColor) {
                            Spacer(modifier = Modifier.weight(1f))
                            Text("✓")
                        }
                    }
                }
            }
        }

        // Reset button
        Button(
            onClick = {
                viewModel.qrSettings = com.egor.qrgen.QrSettings()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reset to Defaults")
        }
    }
}