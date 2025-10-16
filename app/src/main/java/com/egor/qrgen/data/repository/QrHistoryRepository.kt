package com.egor.qrgen.data.repository

import com.egor.qrgen.data.dao.QrHistoryDao
import com.egor.qrgen.data.model.QrHistoryItem
import kotlinx.coroutines.flow.Flow

class QrHistoryRepository(private val qrHistoryDao: QrHistoryDao) {

    fun getLast10Items(): Flow<List<QrHistoryItem>> {
        return qrHistoryDao.getLast10Items()
    }

    suspend fun addToHistory(content: String, qrColor: Int, backgroundColor: Int) {
        val item = QrHistoryItem(
            content = content,
            qrColor = qrColor,
            backgroundColor = backgroundColor
        )
        qrHistoryDao.insert(item)
    }

    suspend fun clearHistory() {
        qrHistoryDao.clearAll()
    }
}