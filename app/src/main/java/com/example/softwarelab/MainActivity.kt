package com.example.softwarelab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.softwarelab.ui.theme.*
import com.example.softwarelab.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FarmerEatsApp()
        }
    }
}

@Composable
fun FarmerEatsApp() {
    val navController = rememberNavController()
    val authViewModel: AuthViewModel = viewModel()

    NavHost(navController = navController, startDestination = "onboarding") {
        composable("onboarding") { OnboardingScreen(navController) }
        composable("login") { LoginScreen(navController, authViewModel) }
        composable("signup_1") { SignupStep1Screen(navController, authViewModel) }
        composable("signup_2") { SignupStep2Screen(navController, authViewModel) }
        composable("signup_3") { SignupStep3Screen(navController, authViewModel) }
        composable("signup_4") { SignupStep4Screen(navController, authViewModel) }
        composable("success_screen") { SuccessScreen(navController) }
    }
}