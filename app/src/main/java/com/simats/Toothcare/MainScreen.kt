package com.simats.Toothcare

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

sealed class BottomBarScreen(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomBarScreen("home", "Home", Icons.Default.Home)
    object Patients : BottomBarScreen("patients", "Patients", Icons.Default.People)
    object Capture : BottomBarScreen("capture", "Capture", Icons.Default.CameraAlt)
    object History : BottomBarScreen("history", "History", Icons.Default.History)
    object Settings : BottomBarScreen("settings", "Settings", Icons.Default.Settings)
}

@Composable
fun MainScreen(
    mainNavController: NavHostController // Controller from AppNavigation.kt
) {
    val bottomNavController = rememberNavController()
    
    Scaffold(
        bottomBar = { BottomBar(navController = bottomNavController) }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            BottomNavGraph(
                navController = bottomNavController,
                mainNavController = mainNavController
            )
        }
    }
}

@Composable
fun BottomNavGraph(
    navController: NavHostController,
    mainNavController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = BottomBarScreen.Home.route
    ) {
        composable(route = BottomBarScreen.Home.route) {
            DashboardScreen(
                onNewAnalysisClick = {
                    navController.navigate(BottomBarScreen.Capture.route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onPatientsClick = {
                    navController.navigate(BottomBarScreen.Patients.route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onHistoryClick = {
                    navController.navigate(BottomBarScreen.History.route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                onVitaGuideClick = {
                    navController.navigate("vita_guide") {
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(route = BottomBarScreen.Patients.route) {
            PatientsScreen()
        }
        composable(route = BottomBarScreen.Capture.route) {
            CaptureScreen(
                onAnalyzeClick = {
                    navController.navigate("results")
                },
                onBackClick = { navController.popBackStack() },
                onHomeClick = {
                    navController.navigate(BottomBarScreen.Home.route) {
                        popUpTo(navController.graph.findStartDestination().id) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(route = "results") {
            ResultsScreen(
                onVitaGuideClick = {
                    navController.navigate("vita_guide")
                },
                onNewAnalysisClick = {
                    navController.navigate(BottomBarScreen.Capture.route) {
                        popUpTo(navController.graph.findStartDestination().id)
                    }
                },
                onBackClick = { navController.popBackStack() },
                onHomeClick = {
                    navController.navigate(BottomBarScreen.Home.route) {
                        popUpTo(navController.graph.findStartDestination().id) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(route = "vita_guide") {
            VitaGuideScreen(
                onBackClick = { navController.popBackStack() },
                onHomeClick = {
                    navController.navigate(BottomBarScreen.Home.route) {
                        popUpTo(navController.graph.findStartDestination().id) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(route = BottomBarScreen.History.route) {
            HistoryScreen()
        }
        composable(route = BottomBarScreen.Settings.route) {
            SettingsScreen(
                onLogoutClick = {
                    mainNavController.navigate("login") {
                        popUpTo(mainNavController.graph.id) { inclusive = true }
                    }
                },
                onNavigateClick = { feature ->
                    when (feature) {
                        "Edit Profile" -> navController.navigate("profile")
                        "Notifications" -> navController.navigate("notifications")
                        "Dark Theme" -> navController.navigate("theme")
                        "Privacy Policy" -> navController.navigate("privacy")
                    }
                }
            )
        }
        composable("profile") { ProfileScreen(onBackClick = { navController.popBackStack() }) }
        composable("notifications") { NotificationsScreen(onBackClick = { navController.popBackStack() }) }
        composable("theme") { ThemeScreen(onBackClick = { navController.popBackStack() }) }
        composable("privacy") { PrivacyPolicyScreen(onBackClick = { navController.popBackStack() }) }
    }
}

@Composable
fun BottomBar(navController: NavHostController) {
    val screens = listOf(
        BottomBarScreen.Home,
        BottomBarScreen.Patients,
        BottomBarScreen.Capture,
        BottomBarScreen.History,
        BottomBarScreen.Settings
    )
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    NavigationBar(
        containerColor = Color.White,
        modifier = Modifier
            .shadow(16.dp, spotColor = Color.Black.copy(alpha = 0.1f))
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
    ) {
        screens.forEach { screen ->
            AddItem(
                screen = screen,
                currentDestination = currentDestination,
                navController = navController
            )
        }
    }
}

@Composable
fun RowScope.AddItem(
    screen: BottomBarScreen,
    currentDestination: NavDestination?,
    navController: NavHostController
) {
    val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
    val isCapture = screen == BottomBarScreen.Capture

    NavigationBarItem(
        label = {
            Text(
                text = screen.title,
                color = if (selected) Color(0xFF3B82F6) else Color(0xFF6B7280),
                fontWeight = if (selected) androidx.compose.ui.text.font.FontWeight.Bold else androidx.compose.ui.text.font.FontWeight.Medium
            )
        },
        icon = {
            if (isCapture) {
                // Special styling for Center Capture button
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(Color(0xFF8B5CF6), Color(0xFF6366F1))
                            )
                        ),
                    contentAlignment = androidx.compose.ui.Alignment.Center
                ) {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = "Navigation Icon",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }
            } else {
                Icon(
                    imageVector = screen.icon,
                    contentDescription = "Navigation Icon",
                    modifier = Modifier.size(24.dp)
                )
            }
        },
        selected = selected,
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = if (isCapture) Color.Transparent else Color(0xFF3B82F6),
            unselectedIconColor = if (isCapture) Color.Transparent else Color(0xFF9CA3AF),
            indicatorColor = Color.Transparent
        ),
        onClick = {
            navController.navigate(screen.route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }
    )
}
