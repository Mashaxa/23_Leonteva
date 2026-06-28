package com.example.a23_leonteva

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// 1. Модель для пунктов нижнего меню
sealed class BottomNavItem(val route: String, val icon: androidx.compose.ui.graphics.vector.ImageVector, val label: String) {
    object Analyzes : BottomNavItem("analyzes", Icons.Filled.List, "Анализы")
    object Results : BottomNavItem("results", Icons.Filled.Info, "Результаты")
    object Support : BottomNavItem("support", Icons.Filled.Email, "Поддержка")
    object Profile : BottomNavItem("profile", Icons.Filled.Person, "Профиль")
}

// 2. Главный экран со скаффолдом и нижним меню
@Composable
fun MainScreen(onBackToLogin: () -> Unit) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Analyzes.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Analyzes.route) { AnalysisScreen() }
            composable(BottomNavItem.Results.route) { EmptyScreen("Результаты") }
            composable(BottomNavItem.Support.route) { EmptyScreen("Поддержка") }
            composable(BottomNavItem.Profile.route) { EmptyScreen("Профиль") }
        }
    }
}

// 3. Нижняя панель навигации
@Composable
fun BottomNavigationBar(navController: NavController) {
    val items = listOf(
        BottomNavItem.Analyzes,
        BottomNavItem.Results,
        BottomNavItem.Support,
        BottomNavItem.Profile
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = BluePrimary,
                    selectedTextColor = BluePrimary,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

// 4. Пустой экран (для Результатов, Поддержки и Профиля)
@Composable
fun EmptyScreen(title: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(text = "Экран $title", fontSize = 20.sp, color = Color.Gray)
    }
}