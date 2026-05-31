package com.example.smartmedicinereminder.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.*
import com.example.smartmedicinereminder.ui.screens.AddMedicineScreen
import com.example.smartmedicinereminder.ui.screens.DashboardScreen
import com.example.smartmedicinereminder.ui.screens.MedicineListScreen
import com.example.smartmedicinereminder.viewmodel.MedicineViewModel

@Composable
fun AppNavigation(
    viewModel: MedicineViewModel
) {

    val navController = rememberNavController()

    val navBackStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute =
        navBackStackEntry?.destination?.route

    Scaffold(

        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = currentRoute == "dashboard",
                    onClick = {
                        navController.navigate("dashboard") {
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            Icons.Default.Dashboard,
                            contentDescription = "Dashboard"
                        )
                    },
                    label = {
                        Text("Dashboard")
                    }
                )

                NavigationBarItem(
                    selected = currentRoute == "add",
                    onClick = {
                        navController.navigate("add") {
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            Icons.Default.Add,
                            contentDescription = "Add"
                        )
                    },
                    label = {
                        Text("Add")
                    }
                )

                NavigationBarItem(
                    selected = currentRoute == "medicines",
                    onClick = {
                        navController.navigate("medicines") {
                            launchSingleTop = true
                        }
                    },
                    icon = {
                        Icon(
                            Icons.Default.List,
                            contentDescription = "Medicines"
                        )
                    },
                    label = {
                        Text("Medicines")
                    }
                )
            }
        }

    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.padding(innerPadding)
        ) {

            composable("dashboard") {
                DashboardScreen(
                    viewModel = viewModel
                )
            }

            composable("add") {
                AddMedicineScreen(
                    viewModel = viewModel
                )
            }

            composable("medicines") {
                MedicineListScreen(
                    viewModel = viewModel
                )
            }
        }
    }
}