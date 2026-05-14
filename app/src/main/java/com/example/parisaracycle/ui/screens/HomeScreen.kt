package com.example.parisaracycle.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.parisaracycle.ui.navigation.Screen
import com.example.parisaracycle.ui.theme.EcoGradient
import com.example.parisaracycle.ui.theme.PrimaryGreen
import com.example.parisaracycle.ui.theme.SurfaceWhite
import com.example.parisaracycle.ui.theme.TextDark
import com.example.parisaracycle.ui.theme.TextGray

@Composable
fun HomeScreen(navController: NavController) {
    var animationPlayed by remember { mutableStateOf(false) }
    val progressAnimation by animateFloatAsState(
        targetValue = if (animationPlayed) 0.65f else 0f,
        animationSpec = tween(durationMillis = 1500)
    )

    LaunchedEffect(Unit) {
        animationPlayed = true
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F8FA)) // EcoRide Background
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        // --- 1. Header & User Profile ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(PrimaryGreen.copy(alpha = 0.1f))
                ) {
                    AsyncImage(
                        model = "https://api.dicebear.com/7.x/avataaars/svg?seed=Arjun",
                        contentDescription = "Avatar",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(
                        text = "Hello, Arjun!",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextDark
                    )
                    Surface(
                        color = PrimaryGreen.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            text = "Active Rider",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 2.dp),
                            color = PrimaryGreen,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            Surface(
                shape = CircleShape,
                color = SurfaceWhite,
                shadowElevation = 2.dp
            ) {
                IconButton(onClick = { /* TODO */ }) {
                    Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = TextDark)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- 2. Eco-Impact Card (Premium Gradient) ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.linearGradient(EcoGradient))
                    .padding(24.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text(
                                text = "Lifetime CO₂ Saved",
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "124.5 kg",
                                color = Color.White,
                                fontSize = 34.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                        Icon(
                            Icons.Default.Eco,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(44.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(28.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        StatItem(label = "Distance", value = "842 km")
                        StatItem(label = "Trees Saved", value = "5.2")
                        StatItem(label = "Calories", value = "12.4k")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- 3. Monthly Progress Section ---
        Text(
            text = "Monthly Progress",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.ExtraBold,
            color = TextDark,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Goal: 100 km", color = TextGray, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                    Text("65 km achieved", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = PrimaryGreen)
                }
                Spacer(modifier = Modifier.height(14.dp))
                LinearProgressIndicator(
                    progress = { progressAnimation },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(CircleShape),
                    color = PrimaryGreen,
                    trackColor = PrimaryGreen.copy(alpha = 0.1f)
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- 4. Feature Quick Actions ---
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            QuickActionCard(
                modifier = Modifier.weight(1f),
                title = "Pit-Stop",
                subtitle = "Find service",
                color = Color(0xFFE3F2FD),
                icon = Icons.Default.Build,
                onClick = { navController.navigate(Screen.Map.route) }
            )
            QuickActionCard(
                modifier = Modifier.weight(1f),
                title = "Safe Route",
                subtitle = "Plan trip",
                color = Color(0xFFE9FFF2),
                icon = Icons.Default.Shield,
                onClick = { navController.navigate(Screen.SafeRoute.route) }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        QuickActionCard(
            modifier = Modifier.fillMaxWidth(),
            title = "Community",
            subtitle = "Connect with riders",
            color = Color(0xFFFFF3E0),
            icon = Icons.Default.Public,
            onClick = { navController.navigate(Screen.Community.route) }
        )
        
        Spacer(modifier = Modifier.height(100.dp)) // Space for BottomNav
    }
}

@Composable
fun StatItem(label: String, value: String) {
    Column {
        Text(text = label, color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp, fontWeight = FontWeight.Medium)
        Text(text = value, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun QuickActionCard(
    modifier: Modifier,
    title: String,
    subtitle: String,
    color: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier.height(120.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .clickable(onClick = onClick)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (title == "Pit-Stop") Color(0xFF1976D2) else PrimaryGreen,
                modifier = Modifier.size(28.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, fontWeight = FontWeight.ExtraBold, color = TextDark, fontSize = 16.sp)
            Text(text = subtitle, fontSize = 12.sp, color = TextGray)
        }
    }
}
