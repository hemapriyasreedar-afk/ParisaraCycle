package com.example.parisaracycle.domain.repository

import com.example.parisaracycle.data.local.entities.DangerReportEntity
import kotlinx.coroutines.flow.Flow

interface DangerRepository {
    fun getDangerReports(): Flow<List<DangerReportEntity>>
    suspend fun reportDanger(report: DangerReportEntity)
    suspend fun verifyReport(reportId: String)
}
