package com.ab.expensync.ui.sampleNav

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ab.expensync.ui.sampleNav.screens.SampleDetails
import com.ab.expensync.ui.sampleNav.screens.SampleHome
import com.ab.expensync.ui.sampleNav.screens.SampleSettings

@Composable
fun SampleNavHost() {
    val navController = rememberNavController()

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = SampleScreen.Home.route
        ) {
            composable(SampleScreen.Home.route) {
                SampleHome(
                    goToDetails = { name ->
                        navController.navigate(SampleScreen.Detail.createRoute(name))
                    },
                    goToSettings = { navController.navigate(SampleScreen.Settings.route) },
                    modifier = Modifier.padding(innerPadding)
                )
            }

            composable(SampleScreen.Detail.route) { param ->
                val name = param.arguments?.getString("name") ?: "Unknown"
                SampleDetails(
                    name = name,
                    goToHome = { navController.navigate(SampleScreen.Home.route) },
                    modifier = Modifier.padding(innerPadding)
                )
            }

            composable(SampleScreen.Settings.route) {
                SampleSettings(
                    goToHome = { navController.navigate(SampleScreen.Home.route) },
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}