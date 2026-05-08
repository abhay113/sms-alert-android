package com.automissedcall.smsreply.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "call_history")
data class CallHistoryEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val phoneNumber: String,
    val timestamp: Long,
    val status: String, // "SENT", "FAILED", "SKIPPED"
    val messageContent: String
)

@Dao
interface CallHistoryDao {
    @Query("SELECT * FROM call_history ORDER BY timestamp DESC")
    fun getAllHistory(): Flow<List<CallHistoryEntry>>

    @Insert
    suspend fun insert(entry: CallHistoryEntry)

    @Query("DELETE FROM call_history")
    suspend fun clearAll()
}

@Database(entities = [CallHistoryEntry::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun callHistoryDao(): CallHistoryDao
}
