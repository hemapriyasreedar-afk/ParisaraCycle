package com.example.parisaracycle.viewmodel

import android.annotation.SuppressLint
import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parisaracycle.model.UserLocation
import com.example.parisaracycle.repository.MainRepository
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.Priority
import com.google.android.gms.maps.model.LatLng
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LocationViewModel @Inject constructor(
    private val fusedLocationClient: FusedLocationProviderClient,
    private val repository: MainRepository
) : ViewModel() {

    private val _currentLocation = MutableStateFlow<LatLng?>(null)
    val currentLocation: StateFlow<LatLng?> = _currentLocation

    @SuppressLint("MissingPermission")
    fun fetchCurrentLocation() {
        fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
            .addOnSuccessListener { location ->
                if (location != null) {
                    val latLng = LatLng(location.latitude, location.longitude)
                    _currentLocation.value = latLng
                    updateBuddyLocation(latLng)
                }
            }
    }

    private fun updateBuddyLocation(latLng: LatLng) {
        viewModelScope.launch {
            repository.updateLocation(
                UserLocation(
                    userId = "User_" + (System.currentTimeMillis() % 1000), // Mock User ID
                    latitude = latLng.latitude,
                    longitude = latLng.longitude,
                )
            )
        }
    }
}
