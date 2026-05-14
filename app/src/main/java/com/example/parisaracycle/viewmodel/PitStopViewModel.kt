package com.example.parisaracycle.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parisaracycle.model.PitStop
import com.example.parisaracycle.repository.MainRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PitStopViewModel @Inject constructor(
    private val repository: MainRepository
) : ViewModel() {
    private val _pitStops = MutableStateFlow<List<PitStop>>(emptyList())
    val pitStops: StateFlow<List<PitStop>> = _pitStops

    init {
        fetchPitStops()
    }

    private fun fetchPitStops() {
        viewModelScope.launch {
            try {
                _pitStops.value = repository.getNearbyPitStops()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}
