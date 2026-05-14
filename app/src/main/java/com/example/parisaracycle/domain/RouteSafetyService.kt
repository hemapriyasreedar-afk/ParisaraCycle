package com.example.parisaracycle.domain

import com.example.parisaracycle.data.remote.ChatRequest
import com.example.parisaracycle.data.remote.Message
import com.example.parisaracycle.data.remote.OpenAIApi
import com.example.parisaracycle.model.DangerReport
import com.example.parisaracycle.model.Ride
import com.google.firebase.firestore.GeoPoint
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RouteSafetyService @Inject constructor(
    private val api: OpenAIApi
) {
    /**
     * Analyzes a proposed route and returns a safety score and recommendations.
     */
    suspend fun analyzeRoute(
        start: GeoPoint,
        end: GeoPoint,
        nearbyHazards: List<DangerReport>
    ): RouteAnalysis {
        // Build a prompt for the AI
        val hazardsDescription = nearbyHazards.joinToString("\n") { 
            "- ${it.type} (${it.severity} severity) at ${it.coordinates?.latitude}, ${it.coordinates?.longitude}"
        }
        
        val prompt = """
            Analyze the cycling route from ${start.latitude},${start.longitude} to ${end.latitude},${end.longitude}.
            The following hazards are reported nearby:
            $hazardsDescription
            
            Provide:
            1. A safety score (0-100).
            2. Recommendations to avoid hazards.
            3. Estimated CO2 savings for this route (approx 0.15kg per km).
        """.trimIndent()

        return try {
            // In a real app, use a proper API key from local.properties or a backend proxy
            /*
            val response = api.getCompletion("Bearer YOUR_KEY", ChatRequest(
                messages = listOf(Message("user", prompt))
            ))
            // Parse response...
            */
            
            // Mock response for prototype
            RouteAnalysis(
                safetyScore = 85,
                recommendations = listOf("Avoid Main Street due to reported pothole.", "Take the bike lane on 5th Ave."),
                estimatedCO2Saved = 1.2
            )
        } catch (e: Exception) {
            RouteAnalysis(70, listOf("Stay on marked bike paths."), 1.0)
        }
    }
}

data class RouteAnalysis(
    val safetyScore: Int,
    val recommendations: List<String>,
    val estimatedCO2Saved: Double
)
