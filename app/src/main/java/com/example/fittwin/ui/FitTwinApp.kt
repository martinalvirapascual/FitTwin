package com.example.fittwin.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.fittwin.ui.components.FitTwinTopBar
import com.example.fittwin.ui.fittingroom.FittingRoomScreen
import com.example.fittwin.ui.home.HomeScreen
import com.example.fittwin.ui.wardrobe.WardrobeScreen

private const val HOME = "home"
private const val WARDROBE = "wardrobe"
private const val FITTING_ROOM = "fitting-room"

@Composable
fun FitTwinApp() {
    val navController = rememberNavController()
    val currentEntry by navController.currentBackStackEntryAsState()
    val route = currentEntry?.destination?.route ?: HOME
    val title =
        when (route) {
            WARDROBE -> "Mi armario"
            FITTING_ROOM -> "Probador"
            else -> "FitTwin"
        }
    val onBack: (() -> Unit)? =
        if (route == HOME) {
            null
        } else {
            { navController.popBackStack() }
        }

    Scaffold(topBar = { FitTwinTopBar(title, onBack) }) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = HOME,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(HOME) {
                HomeScreen(
                    onOpenWardrobe = { navController.navigate(WARDROBE) },
                    onOpenFittingRoom = { navController.navigate(FITTING_ROOM) },
                )
            }
            composable(WARDROBE) {
                WardrobeScreen(onOpenFittingRoom = { navController.navigate(FITTING_ROOM) })
            }
            composable(FITTING_ROOM) {
                FittingRoomScreen(
                    onOpenWardrobe = {
                        if (!navController.popBackStack(WARDROBE, inclusive = false)) {
                            navController.navigate(WARDROBE) { popUpTo(HOME) }
                        }
                    },
                )
            }
        }
    }
}
