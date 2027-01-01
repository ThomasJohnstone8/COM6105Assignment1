package com.example.finalyearprojectcompanion.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.finalyearprojectcompanion.ui.screens.DashboardScreen
import com.example.finalyearprojectcompanion.ui.screens.ProjectProfileScreen

private const val DASHBOARD_ROUTE = "dashboard"
private const val PROJECT_ROUTE = "project"

@Composable
fun CompanionNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = DASHBOARD_ROUTE
    ) {
        composable(DASHBOARD_ROUTE) {
            DashboardScreen(
                onProjectClick = {
                    navController.navigate(PROJECT_ROUTE)
                }
            )
        }

        composable(PROJECT_ROUTE) {
            ProjectProfileScreen(
                onHomeClick = {
                    navController.navigate(DASHBOARD_ROUTE) {
                        popUpTo(DASHBOARD_ROUTE)
                    }
                }
            )
        }
    }
}
