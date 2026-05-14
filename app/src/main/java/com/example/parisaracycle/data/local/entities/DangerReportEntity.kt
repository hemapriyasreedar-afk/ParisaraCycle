package com.example.parisaracycle.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "danger_reports")
data class DangerReportEntity(
    @PrimaryKey val id: String,
    val latitude: Double,
    val longitude: Double,
    val type: String, // POTHOLE, DARK_ROAD, ACCIDENT, etc.
    val severity: Int,
    val description: String,
    val imageUrl: String?,
    val timestamp: Long,
    val verifiedCount: Int
)
