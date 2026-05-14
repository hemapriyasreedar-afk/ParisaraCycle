package com.example.parisaracycle.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parisaracycle.domain.repository.EcoRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class EcoViewModel @Inject constructor(
    private val repository: EcoRepository
) : ViewModel() {

    val co2Saved: StateFlow<Double> = repository.getCO2Saved()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val distance: StateFlow<Double> = repository.getDistanceTraveled()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)
}
