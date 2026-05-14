package com.example.parisaracycle.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import com.example.parisaracycle.domain.repository.EcoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class EcoRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : EcoRepository {

    private val distanceKey = doublePreferencesKey("total_distance")
    private val co2Factor = 0.12 // 120g per km

    override fun getCO2Saved(): Flow<Double> = getDistanceTraveled().map { it * co2Factor }

    override fun getDistanceTraveled(): Flow<Double> = dataStore.data.map { preferences ->
        preferences[distanceKey] ?: 0.0
    }

    override suspend fun recordRide(distanceKm: Double) {
        dataStore.edit { preferences ->
            val current = preferences[distanceKey] ?: 0.0
            preferences[distanceKey] = current + distanceKm
        }
    }
}
