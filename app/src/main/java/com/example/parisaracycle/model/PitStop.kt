package com.example.parisaracycle.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.GeoPoint

data class PitStop(
    val pitStopId: String = "",
    val name: String = "",
    val type: String = "Repair", // Repair, Water, Air, Food, Rest, Emergency
    val coordinates: GeoPoint? = null,
    val rating: Double = 0.0,
    val openStatus: Boolean = true,
    val contact: String = "",
    val availableServices: List<String> = emptyList(),
    val createdAt: Timestamp? = null
)
