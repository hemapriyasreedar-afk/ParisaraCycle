package com.example.parisaracycle.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parisaracycle.model.EcoStats
import com.example.parisaracycle.repository.MainRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

@HiltViewModel
class EcoStatsViewModel @Inject constructor(
    private val repository: MainRepository
) : ViewModel() {
    private val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    private val _dailyStats = MutableStateFlow<List<EcoStats>>(emptyList())
    val dailyStats: StateFlow<List<EcoStats>> = _dailyStats

    fun addDistance(km: Double) {
        viewModelScope.launch {
            val co2Saved = km * 120.0
            val stats = EcoStats(
                co2Saved = co2Saved,
                distanceKm = km,
                date = sdf.format(Date())
            )
            repository.saveEcoStats(stats)
            fetchTodayStats()
        }
    }

    fun fetchTodayStats() {
        viewModelScope.launch {
            val today = sdf.format(Date())
            _dailyStats.value = repository.getDailyStats(today)
        }
    }
}
