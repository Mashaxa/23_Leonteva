package com.example.a23_leonteva

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navOptions

// Цвета из макета
val BluePrimary = Color(0xFF2B7BF6) // Обновлен синий под новый экран
val BlueLight = Color(0xFFD0D9FF)
val GrayText = Color(0xFF9E9E9E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login") {
        composable("login") { LoginScreen(navController) }
        composable("email_code") { EmailCodeScreen(navController) }
        composable("create_password") { CreatePasswordScreen(navController) }
        composable("create_card") { CreateCardScreen(navController) }

        // ДОБАВЛЕН НОВЫЙ ЭКРАН - ГЛАВНОЕ МЕНЮ
        composable("main") {
            MainScreen(
                onBackToLogin = {
                    navController.navigate("login") {
                        popUpTo("main") { inclusive = true }
                    }
                }
            )
        }
    }
}