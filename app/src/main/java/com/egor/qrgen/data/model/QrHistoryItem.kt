package com.egor.qrgen.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "qr_history")
data class QrHistoryItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val content: String,
    val qrColor: Int,
    val backgroundColor: Int,
    // Убираем size
    val timestamp: Long = System.currentTimeMillis()
) {
    val displayContent: String
        get() = if (content.length > 30) content.substring(0, 30) + "..." else content
}