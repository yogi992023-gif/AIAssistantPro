package com.yogi.interviewproject.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yogi.myapplication.SplashScreen
import com.yogi.myapplication.presentation.ui.CollaborateScreen
import com.yogi.myapplication.presentation.ui.PanScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = "Splash_Screen"   // 👈 First screen
    ) {
        composable("Splash_Screen") {
           SplashScreen(navController)
        }

        composable("Register_Screen") {
            PanScreen(navController)
        }

        composable("Collaborate_Screen") {
            CollaborateScreen(navController)
        }
    }
}