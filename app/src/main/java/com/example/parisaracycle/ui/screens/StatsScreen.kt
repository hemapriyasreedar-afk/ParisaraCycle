package com.example.parisaracycle.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.parisaracycle.viewmodel.EcoStatsViewModel

@Composable
fun StatsScreen(viewModel: EcoStatsViewModel = viewModel()) {
    val stats by viewModel.dailyStats.collectAsState()
    val totalCo2 = stats.sumOf { it.co2Saved }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Eco Stats 🌱", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Total CO2 Saved", style = MaterialTheme.typography.titleMedium)
                Text(
                    "${String.format("%.2f", totalCo2)} g",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { viewModel.addDistance(1.0) }) {
            Text("Log 1km Ride 🚴")
        }
    }
}
