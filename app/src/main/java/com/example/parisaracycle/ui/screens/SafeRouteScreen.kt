package com.example.parisaracycle.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.parisaracycle.ui.theme.PrimaryGreen
import com.example.parisaracycle.ui.theme.SurfaceWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SafeRouteScreen(navController: NavController) {
    var selectedRouteType by remember { mutableStateOf("Safest") }

    val routes = listOf(
        RouteOption("Fastest", "12 mins", "4.2 km", Icons.Default.FlashOn, Color(0xFFFFB300), 75),
        RouteOption("Safest", "18 mins", "5.1 km", Icons.Default.Shield, PrimaryGreen, 98),
        RouteOption("Eco-Friendly", "15 mins", "4.5 km", Icons.Default.Eco, Color(0xFF4CAF50), 90)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Plan Your Route", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFF7F8FA))
                .padding(20.dp)
        ) {
            // Destination Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.MyLocation, contentDescription = null, tint = PrimaryGreen, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Current Location", color = Color.Gray)
                    }
                    Divider(modifier = Modifier.padding(vertical = 12.dp), color = Color.LightGray.copy(alpha = 0.5f))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Place, contentDescription = null, tint = Color.Red, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Lalbagh Botanical Garden", fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Select Route Type", fontWeight = FontWeight.ExtraBold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(routes) { route ->
                    RouteCard(
                        route = route,
                        isSelected = selectedRouteType == route.type,
                        onClick = { selectedRouteType = route.type }
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { navController.navigate("map") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
            ) {
                Text("Start Navigation", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun RouteCard(route: RouteOption, isSelected: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) route.color.copy(alpha = 0.1f) else SurfaceWhite
        ),
        border = if (isSelected) androidx.compose.foundation.BorderStroke(2.dp, route.color) else null
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = route.icon,
                contentDescription = null,
                tint = route.color,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(route.type, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("${route.distance} • ${route.time}", fontSize = 13.sp, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("Safety Score", fontSize = 11.sp, color = Color.Gray)
                Text("${route.safetyScore}%", fontWeight = FontWeight.ExtraBold, color = route.color, fontSize = 18.sp)
            }
        }
    }
}

data class RouteOption(
    val type: String,
    val time: String,
    val distance: String,
    val icon: ImageVector,
    val color: Color,
    val safetyScore: Int
)
