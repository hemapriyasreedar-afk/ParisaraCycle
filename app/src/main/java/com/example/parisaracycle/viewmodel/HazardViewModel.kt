package com.example.parisaracycle.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parisaracycle.model.Hazard
import com.example.parisaracycle.repository.MainRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HazardViewModel @Inject constructor(
    private val repository: MainRepository
) : ViewModel() {

    val hazards: StateFlow<List<Hazard>> = repository.getHazards()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun reportHazard(lat: Double, lng: Double, type: String, desc: String) {
        viewModelScope.launch {
            repository.reportHazard(
                Hazard(
                    latitude = lat,
                    longitude = lng,
                    type = type,
                    description = desc
                )
            )
        }
    }
}
