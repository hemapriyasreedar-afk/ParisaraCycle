package com.example.parisaracycle.data.repository

import com.example.parisaracycle.data.local.dao.DangerReportDao
import com.example.parisaracycle.data.local.entities.DangerReportEntity
import com.example.parisaracycle.domain.repository.DangerRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class DangerRepositoryImpl @Inject constructor(
    private val dao: DangerReportDao,
    private val firestore: FirebaseFirestore
) : DangerRepository {

    override fun getDangerReports(): Flow<List<DangerReportEntity>> = dao.getAllReports()

    override suspend fun reportDanger(report: DangerReportEntity) {
        // Save to Local
        dao.insertReports(listOf(report))
        // Save to Firebase
        firestore.collection("danger_reports").document(report.id).set(report).await()
    }

    override suspend fun verifyReport(reportId: String) {
        firestore.collection("danger_reports").document(reportId)
            .update("verifiedCount", com.google.firebase.firestore.FieldValue.increment(1))
            .await()
    }
}
