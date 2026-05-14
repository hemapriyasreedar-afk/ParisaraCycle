package com.example.parisaracycle.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.parisaracycle.ui.theme.DangerRed
import com.example.parisaracycle.ui.theme.PrimaryGreen

@Composable
fun ReportHazardDialog(
    onDismiss: () -> Unit,
    onReport: (type: String, severity: String, description: String) -> Unit
) {
    var type by remember { mutableStateOf("Pothole") }
    var severity by remember { mutableStateOf("Medium") }
    var description by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Report Hazard") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("What did you find?", style = MaterialTheme.typography.labelMedium)
                
                // Hazard Type Selector
                val types = listOf("Pothole", "Water Logging", "Construction", "Poor Lighting")
                ScrollableTabRow(selectedTabIndex = types.indexOf(type), edgePadding = 0.dp) {
                    types.forEach { t ->
                        Tab(selected = type == t, onClick = { type = t }) {
                            Text(t, modifier = Modifier.padding(8.dp))
                        }
                    }
                }

                Text("Severity", style = MaterialTheme.typography.labelMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Low", "Medium", "High").forEach { s ->
                        FilterChip(
                            selected = severity == s,
                            onClick = { severity = s },
                            label = { Text(s) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = if (s == "High") DangerRed else PrimaryGreen
                            )
                        )
                    }
                }

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(onClick = { onReport(type, severity, description) }) {
                Text("Submit Report")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
        shape = RoundedCornerShape(24.dp)
    )
}
