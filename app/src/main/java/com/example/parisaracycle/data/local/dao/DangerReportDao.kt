package com.example.parisaracycle.data.local.dao

import androidx.room.*
import com.example.parisaracycle.data.local.entities.DangerReportEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DangerReportDao {
    @Query("SELECT * FROM danger_reports ORDER BY timestamp DESC")
    fun getAllReports(): Flow<List<DangerReportEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReports(reports: List<DangerReportEntity>)

    @Query("DELETE FROM danger_reports")
    suspend fun clearAll()
}
