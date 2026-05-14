package com.example.parisaracycle.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.parisaracycle.ui.screens.*

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) { SplashScreen(navController) }
        composable(Screen.Onboarding.route) { OnboardingScreen(navController) }
        composable(Screen.Login.route) { LoginScreen(navController) }
        composable(Screen.Register.route) { RegisterScreen(navController) }
        composable(Screen.PhoneLogin.route) { PhoneLoginScreen(navController) }
        composable(Screen.OTPVerify.route) { backStackEntry ->
            val phone = backStackEntry.arguments?.getString("phone") ?: ""
            OTPVerificationScreen(navController, phone)
        }
        composable(Screen.Home.route) { HomeScreen(navController) }
        composable(Screen.Map.route) { MapScreen(navController) }
        composable(Screen.SafeRoute.route) { SafeRouteScreen(navController) }
        composable(Screen.Community.route) { CommunityScreen(navController) }
        composable(Screen.EcoStats.route) { EcoStatsScreen(navController) }
        composable(Screen.Buddy.route) { BuddyScreen(navController) }
        composable(Screen.AITips.route) { AITipsScreen(navController) }
        composable(Screen.Profile.route) { ProfileScreen(navController) }
        composable(Screen.Settings.route) { SettingsScreen(navController) }
    }
}
