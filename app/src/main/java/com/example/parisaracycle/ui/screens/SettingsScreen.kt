package com.example.parisaracycle.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Help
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
fun SettingsScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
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
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            SettingsCategory("App Preferences")
            SettingsItem(Icons.Default.DarkMode, "Dark Mode", "Adjust appearance", true)
            SettingsItem(Icons.Default.Notifications, "Notifications", "Manage alerts", true)
            SettingsItem(Icons.Default.Language, "Language", "English (US)", false)

            Spacer(modifier = Modifier.height(24.dp))

            SettingsCategory("Privacy & Security")
            SettingsItem(Icons.Default.LocationOn, "Location Sharing", "Let buddies see you", true)
            SettingsItem(Icons.Default.Visibility, "Profile Visibility", "Public profile", true)
            SettingsItem(Icons.Default.History, "Ride History", "Private history", false)

            Spacer(modifier = Modifier.height(24.dp))

            SettingsCategory("About")
            SettingsItem(Icons.Default.Info, "Version", "1.0.0 (Production)", false)
            SettingsItem(Icons.Default.Shield, "Privacy Policy", "Read our terms", false)
            SettingsItem(Icons.AutoMirrored.Filled.Help, "Help & Support", "Get assistance", false)

            Spacer(modifier = Modifier.height(32.dp))

            TextButton(
                onClick = { /* TODO */ },
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text("Delete Account", color = Color.Red.copy(alpha = 0.7f))
            }
        }
    }
}

@Composable
fun SettingsCategory(title: String) {
    Text(
        text = title,
        color = PrimaryGreen,
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 12.dp, start = 8.dp)
    )
}

@Composable
fun SettingsItem(icon: ImageVector, title: String, subtitle: String, isToggle: Boolean) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = PrimaryGreen.copy(alpha = 0.1f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = PrimaryGreen,
                    modifier = Modifier
                        .padding(8.dp)
                        .size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
                Text(text = subtitle, fontSize = 12.sp, color = Color.Gray)
            }
            if (isToggle) {
                var checked by remember { mutableStateOf(true) }
                Switch(
                    checked = checked,
                    onCheckedChange = { checked = it },
                    colors = SwitchDefaults.colors(checkedThumbColor = PrimaryGreen)
                )
            } else {
                Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
            }
        }
    }
}
