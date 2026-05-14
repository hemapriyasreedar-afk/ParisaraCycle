package com.example.parisaracycle.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.parisaracycle.viewmodel.EcoViewModel

@Composable
fun EcoStatsScreen(navController: NavController, viewModel: EcoViewModel = hiltViewModel()) {
    val co2 by viewModel.co2Saved.collectAsState()
    val distance by viewModel.distance.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Your Eco Impact", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))
        
        ImpactCard(label = "CO₂ Saved", value = String.format("%.2f kg", co2))
        ImpactCard(label = "Distance", value = String.format("%.2f km", distance))
        ImpactCard(label = "Calories", value = String.format("%.0f kcal", distance * 40))
    }
}

@Composable
fun ImpactCard(label: String, value: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label)
            Text(value, style = MaterialTheme.typography.titleLarge)
        }
    }
}
