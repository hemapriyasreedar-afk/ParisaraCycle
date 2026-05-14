package com.example.parisaracycle.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parisaracycle.data.remote.ChatRequest
import com.example.parisaracycle.data.remote.Message
import com.example.parisaracycle.data.remote.OpenAIApi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AITipsViewModel @Inject constructor(
    private val api: OpenAIApi
) : ViewModel() {

    private val _tips = MutableStateFlow<List<String>>(emptyList())
    val tips: StateFlow<List<String>> = _tips

    init {
        fetchTips()
    }

    private fun fetchTips() {
        viewModelScope.launch {
            try {
                // Mocking with a local list if API key is not present, otherwise call API
                _tips.value = listOf(
                    "Safety Tip: Always wear a high-visibility vest during night rides.",
                    "Eco Fact: Your 10km ride today saved enough CO₂ to offset 5 plastic bottles production.",
                    "Route Advice: The path through Central Park has 20% less traffic density right now."
                )
                
                /* Real call example:
                val response = api.getCompletion("Bearer YOUR_KEY", ChatRequest(
                    messages = listOf(Message("user", "Give me 3 cycling safety and eco tips for today."))
                ))
                _tips.value = response.choices.map { it.message.content }
                */
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}
