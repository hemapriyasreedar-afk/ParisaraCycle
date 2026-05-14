package com.example.parisaracycle.domain.repository

import kotlinx.coroutines.flow.Flow

interface EcoRepository {
    fun getCO2Saved(): Flow<Double>
    fun getDistanceTraveled(): Flow<Double>
    suspend fun recordRide(distanceKm: Double)
}
