package com.Lumfy.streampie

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.Lumfy.streampie.ui.theme.settings.SettingsScreen
import com.Lumfy.streampie.ui.theme.settings.SettingsViewModel

@Composable
fun AppNavGraph(settingsViewModel: SettingsViewModel) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "settings") {
        composable("settings") {
            SettingsScreen(
                viewModel = settingsViewModel,
                onBack = { navController.popBackStack() },
                onSave = { navController.navigate("home") }
            )
        }
        composable("home") {
            Greeting(name = "Streamer")
        }
    }
}