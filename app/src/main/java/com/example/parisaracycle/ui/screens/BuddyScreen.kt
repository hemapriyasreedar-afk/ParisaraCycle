package com.example.parisaracycle.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GroupAdd
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.parisaracycle.ui.theme.PrimaryGreen
import com.example.parisaracycle.ui.theme.SurfaceWhite

@Composable
fun BuddyScreen(navController: NavController) {
    val feedItems = listOf(
        FeedItem("Repair station added near City Center", "2 mins ago", "System"),
        FeedItem("Water logging reported near Town Hall", "15 mins ago", "Arjun"),
        FeedItem("Rahul started a ride toward Vidyanagar", "30 mins ago", "Rahul"),
        FeedItem("Raju Cycle Works opened early today", "1 hour ago", "System")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Text(
            text = "Community Feed",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { /* Find Buddy Logic */ },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
        ) {
            Icon(Icons.Default.GroupAdd, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Find Nearby Buddies")
        }

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(feedItems) { item ->
                ActivityCard(item)
            }
        }
    }
}

@Composable
fun ActivityCard(item: FeedItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray.copy(alpha = 0.3f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Info, contentDescription = null, tint = PrimaryGreen)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = item.message, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Row {
                    Text(text = item.author, fontSize = 12.sp, color = Color.Gray)
                    Text(text = " • ", fontSize = 12.sp, color = Color.Gray)
                    Text(text = item.time, fontSize = 12.sp, color = Color.Gray)
                }
            }
        }
    }
}

data class FeedItem(val message: String, val time: String, val author: String)
