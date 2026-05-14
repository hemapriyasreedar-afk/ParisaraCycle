package com.example.parisaracycle.model

data class Hazard(
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val type: String = "",
    val description: String = ""
)
