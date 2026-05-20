package com.example.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.database.model.SummaryEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface SummaryDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertSummary(summary: SummaryEntity)

    @Update
    suspend fun updateSummary(summary: SummaryEntity)

    @Delete
    suspend fun deleteSummary(summary: SummaryEntity)

    @Query("SELECT * FROM summary WHERE summary_id = :summaryId")
    fun getSummary(summaryId: Int): Flow<SummaryEntity>

    @Query("SELECT * FROM summary ORDER BY created_time DESC")
    fun getAllSummary(): Flow<List<SummaryEntity>>
}