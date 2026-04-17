package com.example.login_signup

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.login_signup.screen.Home
import com.example.login_signup.screen.Login
import com.example.login_signup.screen.SignUp
import com.example.login_signup.screen.Welcome

@Composable
fun Nav(AuthViewModel:AuthViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "Welcome") {
        composable("Welcome") {
            Welcome(navController)
        }
        composable("Login") {
            Login(navController, AuthViewModel)
        }
        composable("SignUp") {
            SignUp(navController,  AuthViewModel)
        }
        composable("Home") {
            Home(navController,AuthViewModel)

        }
    }
}