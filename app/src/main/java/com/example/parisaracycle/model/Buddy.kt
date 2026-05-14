package com.example.parisaracycle.model

import com.google.firebase.firestore.GeoPoint

data class Buddy(
    val userId: String = "",
    val name: String = "",
    val currentLocation: GeoPoint? = null,
    val lastSeen: Long = System.currentTimeMillis(),
    val isActive: Boolean = false
)
