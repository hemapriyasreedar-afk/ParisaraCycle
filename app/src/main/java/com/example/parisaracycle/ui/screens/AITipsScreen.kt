package com.example.parisaracycle.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.parisaracycle.viewmodel.AITipsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AITipsScreen(navController: NavController, viewModel: AITipsViewModel = hiltViewModel()) {
    val tips by viewModel.tips.collectAsState()

    Scaffold(
        topBar = {
            MediumTopAppBar(title = { Text("GenAI Cycling Guide") })
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            item {
                Text(
                    "Personalized Safety Tips",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
            items(tips) { tip ->
                AITipCard(tip)
            }
        }
    }
}

@Composable
fun AITipCard(content: String) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = content,
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyLarge
        )
    }
}
