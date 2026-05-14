package com.example.parisaracycle.model

import com.google.firebase.Timestamp
import com.google.firebase.firestore.GeoPoint

data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val profileImage: String = "",
    val ecoScore: Int = 0,
    val riderLevel: String = "Beginner",
    val totalDistance: Double = 0.0,
    val totalCO2Saved: Double = 0.0,
    val totalCaloriesBurned: Double = 0.0,
    val treesSavedEquivalent: Double = 0.0,
    val achievements: List<String> = emptyList(),
    val emergencyContacts: List<String> = emptyList(),
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null,
    val currentLocation: GeoPoint? = null,
    val onlineStatus: String = "offline"
)

data class Ride(
    val rideId: String = "",
    val userId: String = "",
    val startLocation: GeoPoint? = null,
    val destination: GeoPoint? = null,
    val routeType: String = "Safest",
    val routeSafetyScore: Int = 0,
    val distance: Double = 0.0,
    val duration: Long = 0, // in seconds
    val caloriesBurned: Double = 0.0,
    val CO2Saved: Double = 0.0,
    val ridePathCoordinates: List<GeoPoint> = emptyList(),
    val startedAt: Timestamp? = null,
    val endedAt: Timestamp? = null,
    val weatherCondition: String = "",
    val pollutionLevel: String = ""
)

data class EcoStats(
    val userId: String = "",
    val dailyDistance: Double = 0.0,
    val weeklyDistance: Double = 0.0,
    val monthlyDistance: Double = 0.0,
    val lifetimeDistance: Double = 0.0,
    val dailyCO2: Double = 0.0,
    val monthlyCO2: Double = 0.0,
    val caloriesBurned: Double = 0.0,
    val treesEquivalent: Double = 0.0,
    val activeRideDays: Int = 0,
    val co2Saved: Double = 0.0,
    val distanceKm: Double = 0.0,
    val date: String = "",
    val updatedAt: Timestamp? = null
)

data class DangerReport(
    val reportId: String = "",
    val userId: String = "",
    val type: String = "Pothole", // Pothole, Water logging, Broken road, etc.
    val severity: String = "Low", // Low, Medium, High
    val description: String = "",
    val imageUrl: String = "",
    val coordinates: GeoPoint? = null,
    val roadName: String = "",
    val upvotes: Int = 0,
    val confirmations: Int = 0,
    val commentsCount: Int = 0,
    val createdAt: Timestamp? = null,
    val status: String = "pending", // pending, verified, resolved
    val verified: Boolean = false
)

data class Comment(
    val commentId: String = "",
    val reportId: String = "",
    val userId: String = "",
    val text: String = "",
    val createdAt: Timestamp? = null
)

data class ActivityFeedItem(
    val activityId: String = "",
    val type: String = "", // new_ride, danger_report, etc.
    val message: String = "",
    val userId: String = "",
    val timestamp: Timestamp? = null,
    val metadata: Map<String, Any> = emptyMap()
)

data class RideBuddy(
    val userId: String = "",
    val currentRoute: List<GeoPoint> = emptyList(),
    val averageSpeed: Double = 0.0,
    val availabilityStatus: String = "Available", // Riding, Available, Offline
    val destination: String = "",
    val currentCoordinates: GeoPoint? = null,
    val lastUpdated: Timestamp? = null
)
