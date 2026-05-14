package com.example.parisaracycle.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.parisaracycle.ui.navigation.NavGraph
import com.example.parisaracycle.ui.navigation.Screen
import com.example.parisaracycle.ui.theme.PrimaryGreen
import com.example.parisaracycle.ui.theme.SurfaceWhite

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val navItems = listOf(
        NavigationItem("Home", Screen.Home.route, Icons.Default.Home, Icons.Outlined.Home),
        NavigationItem("Map", Screen.Map.route, Icons.Default.Map, Icons.Outlined.Map),
        NavigationItem("Safe Route", Screen.SafeRoute.route, Icons.Default.Shield, Icons.Outlined.Shield),
        NavigationItem("Community", Screen.Community.route, Icons.Default.Public, Icons.Outlined.Public),
        NavigationItem("Profile", Screen.Profile.route, Icons.Default.Person, Icons.Outlined.Person)
    )

    val showBottomBar = currentRoute in navItems.map { it.route }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    containerColor = SurfaceWhite,
                    tonalElevation = 8.dp
                ) {
                    navItems.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationBarItem(
                            icon = { 
                                Icon(
                                    imageVector = if (selected) item.icon else item.unselectedIcon, 
                                    contentDescription = item.label,
                                    tint = if (selected) PrimaryGreen else Color.Gray
                                ) 
                            },
                            label = { 
                                Text(
                                    text = item.label,
                                    color = if (selected) PrimaryGreen else Color.Gray,
                                    fontWeight = if (selected) androidx.compose.ui.text.font.FontWeight.Bold else androidx.compose.ui.text.font.FontWeight.Normal
                                ) 
                            },
                            selected = selected,
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = PrimaryGreen.copy(alpha = 0.12f)
                            ),
                            onClick = {
                                if (currentRoute != item.route) {
                                    navController.navigate(item.route) {
                                        popUpTo(navController.graph.startDestinationId) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Surface(modifier = Modifier.padding(innerPadding)) {
            NavGraph(navController = navController)
        }
    }
}

data class NavigationItem(
    val label: String,
    val route: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val unselectedIcon: androidx.compose.ui.graphics.vector.ImageVector
)
