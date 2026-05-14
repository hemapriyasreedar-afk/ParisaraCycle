package com.example.parisaracycle.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parisaracycle.model.UserLocation
import com.example.parisaracycle.repository.MainRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class BuddyViewModel @Inject constructor(
    private val repository: MainRepository
) : ViewModel() {

    val buddies: StateFlow<List<UserLocation>> = repository.getNearbyBuddies()
        .map { list ->
            list.map { buddy ->
                UserLocation(
                    userId = buddy.userId,
                    latitude = buddy.currentCoordinates?.latitude ?: 0.0,
                    longitude = buddy.currentCoordinates?.longitude ?: 0.0
                )
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}
