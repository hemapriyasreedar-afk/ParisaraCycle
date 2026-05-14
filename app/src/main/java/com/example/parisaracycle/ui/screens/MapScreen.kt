package com.example.parisaracycle.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.example.parisaracycle.ui.theme.PrimaryGreen
import com.example.parisaracycle.ui.theme.SurfaceWhite
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import kotlinx.coroutines.launch

@SuppressLint("MissingPermission")
@Composable
fun MapScreen(navController: NavController) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val fusedLocationClient = remember { LocationServices.getFusedLocationProviderClient(context) }
    
    // Central location for demo
    val bangaloreCenter = LatLng(12.9716, 77.5946)

    var hasLocationPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
        onResult = { permissions ->
            hasLocationPermission = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                    permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        }
    )

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(bangaloreCenter, 14f)
    }

    val properties by remember(hasLocationPermission) {
        mutableStateOf(
            MapProperties(
                isMyLocationEnabled = hasLocationPermission,
                isTrafficEnabled = true,
                isBuildingEnabled = true,
                mapType = MapType.NORMAL
            )
        )
    }

    val uiSettings by remember {
        mutableStateOf(
            MapUiSettings(
                myLocationButtonEnabled = false,
                zoomControlsEnabled = false,
                compassEnabled = true
            )
        )
    }

    LaunchedEffect(hasLocationPermission) {
        if (hasLocationPermission) {
            fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                location?.let {
                    scope.launch {
                        cameraPositionState.animate(
                            CameraUpdateFactory.newLatLngZoom(
                                LatLng(it.latitude, it.longitude),
                                15f
                            )
                        )
                    }
                }
            }
        } else {
            launcher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    val filters = listOf(
        MapFilter("Repair", Icons.Default.Build),
        MapFilter("Water", Icons.Default.LocalDrink),
        MapFilter("Air", Icons.Default.Air),
        MapFilter("Food", Icons.Default.Restaurant),
        MapFilter("Safe", Icons.Default.Shield)
    )

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFFDF5E6))) { // Fallback beige background
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = properties,
            uiSettings = uiSettings,
            onMapLongClick = { latLng ->
                // TODO: Open Danger Report Dialog
                println("Long clicked at $latLng")
            }
        ) {
            // Safe Route Polyline (Demo)
            Polyline(
                points = listOf(
                    bangaloreCenter,
                    LatLng(12.9750, 77.5920),
                    LatLng(12.9780, 77.5910),
                    LatLng(12.9820, 77.6050)
                ),
                color = PrimaryGreen,
                width = 12f
            )

            // Main Green Bike Service Pin
            Marker(
                state = MarkerState(position = bangaloreCenter),
                title = "Parisara Bike Hub",
                snippet = "Premium Service | Open Now",
                icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN)
            )

            // Other location pins
            Marker(
                state = MarkerState(position = LatLng(12.9780, 77.5910)),
                title = "Hydration Point",
                snippet = "Free RO Water",
                icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)
            )

            Marker(
                state = MarkerState(position = LatLng(12.9650, 77.5890)),
                title = "Safe Route Entry",
                snippet = "Low Traffic Zone",
                icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ORANGE)
            )

            Marker(
                state = MarkerState(position = LatLng(12.9820, 77.6050)),
                title = "Air Station",
                snippet = "Auto-inflation available",
                icon = BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)
            )
        }

        // --- Glassmorphic Search Bar ---
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .align(Alignment.TopCenter),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite.copy(alpha = 0.95f)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Row(
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Search, contentDescription = null, tint = PrimaryGreen)
                Spacer(modifier = Modifier.width(12.dp))
                Text("Search cycling routes...", color = Color.Gray, fontSize = 16.sp)
            }
        }

        // --- Filter Chips ---
        LazyRow(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 100.dp),
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(filters) { filter ->
                FilterChip(
                    selected = false,
                    onClick = { /* TODO: Filter logic */ },
                    label = { Text(filter.name, fontWeight = FontWeight.Medium) },
                    leadingIcon = { Icon(filter.icon, contentDescription = null, modifier = Modifier.size(18.dp)) },
                    colors = FilterChipDefaults.filterChipColors(
                        containerColor = SurfaceWhite,
                        labelColor = Color.DarkGray
                    ),
                    shape = RoundedCornerShape(12.dp),
                    border = null,
                    elevation = FilterChipDefaults.filterChipElevation(elevation = 2.dp)
                )
            }
        }

        // --- My Location FAB ---
        FloatingActionButton(
            onClick = {
                if (hasLocationPermission) {
                    fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                        location?.let {
                            scope.launch {
                                cameraPositionState.animate(
                                    CameraUpdateFactory.newLatLngZoom(
                                        LatLng(it.latitude, it.longitude),
                                        15f
                                    )
                                )
                            }
                        }
                    }
                } else {
                    launcher.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION))
                }
            },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(bottom = 120.dp, end = 20.dp),
            containerColor = SurfaceWhite,
            contentColor = PrimaryGreen,
            shape = CircleShape
        ) {
            Icon(Icons.Default.MyLocation, contentDescription = "My Location")
        }

        // --- Bottom Pit Stop Card ---
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(20.dp),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(PrimaryGreen.copy(alpha = 0.1f), RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Build, contentDescription = null, tint = PrimaryGreen, modifier = Modifier.size(28.dp))
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("Cycle Service Pro", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
                    Text("Open until 8:00 PM • 500m away", fontSize = 13.sp, color = Color.Gray)
                }
                Button(
                    onClick = { /* TODO: Directions */ },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen),
                    modifier = Modifier.height(48.dp)
                ) {
                    Text("Navigate", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

data class MapFilter(val name: String, val icon: ImageVector)
