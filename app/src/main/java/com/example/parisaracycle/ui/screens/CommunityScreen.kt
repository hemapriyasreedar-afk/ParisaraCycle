package com.example.parisaracycle.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.example.parisaracycle.ui.theme.PrimaryGreen
import com.example.parisaracycle.ui.theme.SurfaceWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunityScreen(navController: NavController) {
    val posts = listOf(
        CommunityPost("Arjun K.", "Just completed my morning ride! 15km done. Feeling great! 🚴‍♂️", "2h ago", 24, 5, "https://api.dicebear.com/7.x/avataaars/svg?seed=Arjun"),
        CommunityPost("Meera S.", "Watch out! Heavy water logging near the main gate of Cubbon Park. 🌊", "4h ago", 12, 18, "https://api.dicebear.com/7.x/avataaars/svg?seed=Meera"),
        CommunityPost("Rahul R.", "New repair shop opened near Indiranagar. Very friendly staff! 🛠️", "1d ago", 45, 2, "https://api.dicebear.com/7.x/avataaars/svg?seed=Rahul")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Community Feed", fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { /* TODO: Post */ }) {
                        Icon(Icons.Default.AddPhotoAlternate, contentDescription = "Post")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* TODO: New Post */ },
                containerColor = PrimaryGreen,
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Create, contentDescription = "New Post")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFF7F8FA)),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(posts) { post ->
                PostCard(post)
            }
        }
    }
}

@Composable
fun PostCard(post: CommunityPost) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = post.avatarUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.LightGray.copy(alpha = 0.2f)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(post.author, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Text(post.time, fontSize = 12.sp, color = Color.Gray)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(post.content, fontSize = 15.sp, lineHeight = 22.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Divider(color = Color.LightGray.copy(alpha = 0.3f))
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.FavoriteBorder, contentDescription = null, modifier = Modifier.size(20.dp), tint = Color.Gray)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(post.likes.toString(), fontSize = 13.sp, color = Color.Gray)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ChatBubbleOutline, contentDescription = null, modifier = Modifier.size(20.dp), tint = Color.Gray)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(post.comments.toString(), fontSize = 13.sp, color = Color.Gray)
                }
                Spacer(modifier = Modifier.weight(1f))
                Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(20.dp), tint = Color.Gray)
            }
        }
    }
}

data class CommunityPost(
    val author: String,
    val content: String,
    val time: String,
    val likes: Int,
    val comments: Int,
    val avatarUrl: String
)
