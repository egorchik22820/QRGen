package com.egor.qrgen.data.dao

import androidx.room.*
import com.egor.qrgen.data.model.QrHistoryItem
import kotlinx.coroutines.flow.Flow

@Dao
interface QrHistoryDao {

    @Query("SELECT * FROM qr_history ORDER BY timestamp DESC LIMIT 10")
    fun getLast10Items(): Flow<List<QrHistoryItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: QrHistoryItem)

    @Query("DELETE FROM qr_history")
    suspend fun clearAll()

    @Query("SELECT COUNT(*) FROM qr_history")
    suspend fun getCount(): Int
}