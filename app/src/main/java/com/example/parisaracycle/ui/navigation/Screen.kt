package com.example.parisaracycle.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object Register : Screen("register")
    object PhoneLogin : Screen("phone_login")
    object OTPVerify : Screen("otp_verify/{phone}") {
        fun createRoute(phone: String) = "otp_verify/$phone"
    }
    object Home : Screen("home")
    object Map : Screen("map")
    object SafeRoute : Screen("safe_route")
    object Community : Screen("community")
    object EcoStats : Screen("eco_stats")
    object Buddy : Screen("buddy")
    object AITips : Screen("ai_tips")
    object Profile : Screen("profile")
    object Settings : Screen("settings")
}
