package com.example.parisaracycle.utils

// Note: BuildConfig fields are generated after a successful build with the Secrets Plugin.
// If you see errors here, please build/sync your project first.
import com.example.parisaracycle.BuildConfig

object ConfigLoader {
    
    /**
     * Validates and returns the Google Maps API Key.
     */
    fun getMapsApiKey(): String {
        // The Secrets Plugin will inject this into BuildConfig
        // val key = BuildConfig.MAPS_API_KEY
        // return validateKey(key, "MAPS_API_KEY")
        return "PLACEHOLDER_MAPS_KEY" // Placeholder until build generates actual field
    }

    /**
     * Validates and returns the OpenAI API Key.
     */
    fun getOpenAiApiKey(): String {
        // val key = BuildConfig.OPENAI_API_KEY
        // return validateKey(key, "OPENAI_API_KEY")
        return "PLACEHOLDER_OPENAI_KEY" // Placeholder until build generates actual field
    }

    private fun validateKey(key: String, name: String): String {
        if (key.isEmpty() || key == "UNSPECIFIED" || key.startsWith("YOUR_")) {
            throw IllegalStateException(
                "Critical Error: $name is missing or invalid. " +
                "Please add it to 'secrets.properties' in the project root."
            )
        }
        return key
    }

    fun <T> safeLoad(block: () -> T, onError: (String) -> Unit): T? {
        return try {
            block()
        } catch (e: Exception) {
            onError(e.message ?: "Configuration error occurred.")
            null
        }
    }
}
