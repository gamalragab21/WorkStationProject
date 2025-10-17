package net.workSation.workstationexampleapp.app.navigation

import android.window.SplashScreen
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import net.workSation.workstationexampleapp.app.screens.landing.presentation.LandingScreen

interface AppScreen {
    val route: String

    fun register(
        navGraphBuilder: NavGraphBuilder,
        navController: NavHostController,
        providers: ScreenProviders
    ) {
    }
}

object ScreenRegistry {
    val mainAppScreens: List<AppScreen> = listOf(
        LandingScreen
    )
}